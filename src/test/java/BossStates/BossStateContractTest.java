package BossStates;

import Entities.Boss;
import Entities.Player;
import Managers.SoundManager;
import ProjectiesLogic.BulletPool;
import System.ParticleSystem;
import javafx.animation.Interpolator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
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
                state("Phase3State3", Phase3State3::new, 20)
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
