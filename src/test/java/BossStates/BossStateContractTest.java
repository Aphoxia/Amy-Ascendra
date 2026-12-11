package BossStates;

import Entities.Boss;
import Entities.Player;
import Managers.SoundManager;
import ProjectiesLogic.Bullet;
import ProjectiesLogic.BulletPool;
import System.ParticleSystem;
import UI.CharacterScroller;
import javafx.animation.Interpolator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import support.FxBase;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class BossStateContractTest extends FxBase {
    private static final double STEP = 0.125;

    @ParameterizedTest(name = "{0}")
    @MethodSource("attacks")
    void attackFiresAndFinishesAtItsDuration(
            String name, Function<BulletPool, BossState> create, double duration) throws Exception {
        withGameState(() -> {
            BulletPool pool = new BulletPool(256);
            Boss boss = new Boss(640, 120, 1, 96, pool);
            new Player(-10_000, -10_000, 128, .0625, new BulletPool(0));
            if (name.equals("Phase2State1") || name.equals("Phase3State2")) {
                new CharacterScroller();
            }
            BossState attack = create.apply(pool);
            ParticleSystem.INSTANCE.resetParticleSystem();

            try {
                attack.enter(boss);
                boolean fired = false;
                for (int tick = 1; tick * STEP < duration; tick++) {
                    assertFalse(attack.update(boss, STEP), "Finished at tick " + tick);
                    fired |= !pool.getActiveBullets().isEmpty();
                    pool.updateAll(STEP);
                    ParticleSystem.INSTANCE.update(STEP);
                }

                assertTrue(fired, "The attack never spawned a projectile");
                assertTrue(attack.update(boss, STEP), "Did not finish at " + duration);
                attack.exit(boss);
                attack.enter(boss);
                assertFalse(attack.update(boss, STEP), "Re-entry must start a new timeline");
            } finally {
                attack.exit(boss);
                ParticleSystem.INSTANCE.resetParticleSystem();
            }
        });
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("transitions")
    void transitionEndsAtItsDurationWithoutFiring(
            String name, Function<BulletPool, BossState> create, double duration) throws Exception {
        withGameState(() -> {
            BulletPool pool = new BulletPool(0);
            Boss boss = new Boss(640, 120, 1, 96, pool);
            BossState transition = create.apply(pool);
            transition.enter(boss);

            try {
                assertFalse(transition.update(boss, duration - STEP));
                assertTrue(transition.update(boss, STEP));
                assertTrue(pool.getActiveBullets().isEmpty());
            } finally {
                transition.exit(boss);
                SoundManager.instance.stopMusic();
            }
        });
    }

    @Test
    void firstAttackRunsItsOpeningMoveAndDoesNotLoseActionsWhenTimeJumps() throws Exception {
        withGameState(() -> {
            BulletPool pool = new BulletPool(0);
            RecordingBoss boss = new RecordingBoss(pool);
            Phase1State1 attack = new Phase1State1(pool);

            attack.enter(boss);
            assertFalse(attack.update(boss, 0.5));
            assertEquals(List.of(1.0), boss.moveDurations);
            assertEquals(640, boss.getx(), 1e-9);
            assertEquals(110, boss.gety(), 1e-9);
            attack.exit(boss);

            boss.moveDurations.clear();
            attack.enter(boss);
            assertTrue(attack.update(boss, 100));
            assertEquals(List.of(1.0, 0.5, 0.5, 0.5, 0.5, 0.5), boss.moveDurations);
            attack.exit(boss);
        });
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("openingVolleys")
    void newPhaseThreePatternsWaitForTheirOpeningVolley(
            String name, Function<BulletPool, BossState> create, double start, int expectedBullets) throws Exception {
        withGameState(() -> {
            BulletPool pool = new BulletPool(16);
            Boss boss = new Boss(640, 120, 1, 96, pool);
            new Player(-10_000, -10_000, 128, .0625, new BulletPool(0));
            BossState attack = create.apply(pool);

            attack.enter(boss);
            try {
                assertFalse(attack.update(boss, start - STEP));
                assertTrue(pool.getActiveBullets().isEmpty());

                assertFalse(attack.update(boss, STEP));
                assertEquals(expectedBullets, pool.getActiveBullets().size());
            } finally {
                attack.exit(boss);
            }
        });
    }

    @Test
    void phaseThreeRingStartsAtFourSecondsFromTheBossPosition() throws Exception {
        withGameState(() -> {
            BulletPool pool = new BulletPool(64);
            Boss boss = new Boss(640, 140, 1, 96, pool);
            new Player(-10_000, -10_000, 128, .0625, new BulletPool(0));
            BossState attack = new Phase3State1(pool);
            attack.enter(boss);

            try {
                attack.update(boss, 4 - STEP);
                assertEquals(0, bulletsAtBoss(pool, boss));
                attack.update(boss, STEP);
                assertEquals(20, bulletsAtBoss(pool, boss));
            } finally {
                attack.exit(boss);
            }
        });
    }

    @ParameterizedTest(name = "edge x={1}")
    @CsvSource({"2.0,370", "3.5,910"})
    void phaseThreeEdgeBulletsSurviveTheOldExpiryAndExpireAtTenSeconds(
            double startsAt, double edgeX) throws Exception {
        withGameState(() -> {
            BulletPool pool = new BulletPool(64);
            Boss boss = new Boss(640, 120, 1, 96, pool);
            new Player(-10_000, -10_000, 128, .0625, new BulletPool(0));
            BossState attack = new Phase3State3(pool);
            attack.enter(boss);

            try {
                attack.update(boss, startsAt - STEP);
                assertTrue(pool.getActiveBullets().stream().noneMatch(bullet -> bullet.getX() == edgeX));
                attack.update(boss, STEP);
                Bullet edgeBullet = pool.getActiveBullets().stream()
                        .filter(bullet -> bullet.getX() == edgeX)
                        .findFirst().orElseThrow();
                edgeBullet.update(2);
                assertTrue(edgeBullet.isActive());
                edgeBullet.update(8);
                assertFalse(edgeBullet.isActive());
            } finally {
                attack.exit(boss);
            }
        });
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("movingObstacles")
    void restartingAnAttackDisablesLeftoverHitboxesUntilTheyReactivate(
            String name, Function<BulletPool, BossState> create, double activationTime,
            double spawnX, double spawnY) throws Exception {
        withGameState(() -> {
            BulletPool pool = new BulletPool(64);
            Boss boss = new Boss(640, 120, 1, 96, pool);
            Player player = new Player(-10_000, -10_000, 128, .0625, new BulletPool(0)) {
                @Override
                public void resetInvincibleElapse() {
                    // Contact damage is the only effect this case observes.
                }
            };
            BossState attack = create.apply(pool);
            attack.enter(boss);

            try {
                for (int tick = 1; tick * STEP <= activationTime; tick++) {
                    attack.update(boss, STEP);
                    pool.updateAll(STEP);
                    ParticleSystem.INSTANCE.update(STEP);
                }

                attack.exit(boss);
                attack.enter(boss);
                player.setX(spawnX);
                player.setY(spawnY);
                int hpBeforeContact = player.getHitpoint();

                attack.update(boss, 0);

                assertEquals(hpBeforeContact, player.getHitpoint());
            } finally {
                attack.exit(boss);
            }
        });
    }

    @Test
    void lastAttackStartsInWavesAndDoesNotFinishOnATimer() throws Exception {
        withGameState(() -> {
            BulletPool pool = new BulletPool(32);
            Boss boss = new Boss(640, 120, 1, 96, pool);
            new Player(640, 540, 128, .0625, new BulletPool(0));
            new CharacterScroller();
            BossState attack = new PHASELAST(pool);
            attack.enter(boss);

            try {
                assertFalse(attack.update(boss, 1 - STEP));
                assertTrue(pool.getActiveBullets().isEmpty());
                assertFalse(attack.update(boss, STEP));
                assertEquals(1, pool.getActiveBullets().size(), "The aimed spawner fires first");

                assertFalse(attack.update(boss, 1 - STEP));
                int beforeFirstRingWave = pool.getActiveBullets().size();
                assertFalse(attack.update(boss, STEP));
                assertEquals(20, pool.getActiveBullets().size() - beforeFirstRingWave);
                assertFalse(attack.update(boss, 30), "Only defeating the boss ends the final attack");
            } finally {
                attack.exit(boss);
            }
        });
    }

    private static long bulletsAtBoss(BulletPool pool, Boss boss) {
        return pool.getActiveBullets().stream()
                .filter(bullet -> bullet.getX() == boss.getx() && bullet.getY() == boss.gety())
                .count();
    }

    private static Stream<Arguments> openingVolleys() {
        return Stream.of(
                Arguments.of("Phase3State4", (Function<BulletPool, BossState>) Phase3State4::new, 2.0, 8),
                Arguments.of("Phase3State5", (Function<BulletPool, BossState>) Phase3State5::new, 0.5, 4),
                Arguments.of("Phase3State6", (Function<BulletPool, BossState>) Phase3State6::new, 1.5, 12)
        );
    }

    private static Stream<Arguments> movingObstacles() {
        return Stream.of(
                Arguments.of("Phase2State4", (Function<BulletPool, BossState>) Phase2State4::new, 0.25, 640, -40),
                Arguments.of("Phase2State5", (Function<BulletPool, BossState>) Phase2State5::new, 14.0, 340, -30),
                Arguments.of("Phase2State6", (Function<BulletPool, BossState>) Phase2State6::new, 0.25, 340, 540)
        );
    }

    private static Stream<Arguments> attacks() {
        return Stream.of(
                state("Phase1State1", Phase1State1::new, 10),
                state("Phase1State2", Phase1State2::new, 10),
                state("Phase1State3", Phase1State3::new, 15),
                state("Phase1State4", Phase1State4::new, 15),
                state("Phase1State5", Phase1State5::new, 15),
                state("Phase1State6", Phase1State6::new, 1.5),
                state("Phase2State1", Phase2State1::new, 14),
                state("Phase2State2", Phase2State2::new, 18),
                state("Phase2State3", Phase2State3::new, 15),
                state("Phase2State4", Phase2State4::new, 3),
                state("Phase2State5", Phase2State5::new, 20),
                state("Phase2State6", Phase2State6::new, 4),
                state("Phase2State7", Phase2State7::new, 24),
                state("Phase2_3Shared", Phase2_3Shared::new, 2),
                state("Phase3State1", Phase3State1::new, 25),
                state("Phase3State2", Phase3State2::new, 20),
                state("Phase3State3", Phase3State3::new, 20),
                state("Phase3State4", Phase3State4::new, 15),
                state("Phase3State5", Phase3State5::new, 6),
                state("Phase3State6", Phase3State6::new, 3)
        );
    }

    private static Stream<Arguments> transitions() {
        return Stream.of(
                state("PHASEENTER", PHASEENTER::new, 7.5),
                state("PHASEEND", PHASEEND::new, 3),
                state("PHASEDEATH", PHASEDEATH::new, 999)
        );
    }

    private static Arguments state(String name, Function<BulletPool, BossState> create, double duration) {
        return Arguments.of(name, create, duration);
    }

    private static final class RecordingBoss extends Boss {
        private final List<Double> moveDurations = new ArrayList<>();

        RecordingBoss(BulletPool pool) {
            super(0, 0, 1, 96, pool);
        }

        @Override
        public void moveTo(double x, double y, double duration, Interpolator easing) {
            moveDurations.add(duration);
            setX(x);
            setY(y);
        }
    }
}
