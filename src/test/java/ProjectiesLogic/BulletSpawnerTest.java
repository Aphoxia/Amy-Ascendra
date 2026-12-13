package ProjectiesLogic;

import Entities.Player;
import SpriteLoader.BulletType;
import org.junit.jupiter.api.Test;
import support.FxBase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BulletSpawnerTest extends FxBase {
    private final BulletPool pool = new BulletPool(20);

    @Test
    void firesAtAnExactIntervalThenWaitsThroughCooldown() {
        BulletSpawner spawner = spawner(1, 0, 0, 0, 1);
        spawner.setBurstInterval(0.25);
        spawner.setShotsPerBurst(3);
        spawner.setCooldownTime(0.5);
        assertEquals(0.25, spawner.getBurstInterval(), 1e-9);
        assertEquals(0.5, spawner.getCooldownTime(), 1e-9);
        spawner.update(0.125);
        assertEquals(0.125, spawner.getElapse(), 1e-9);
        assertTrue(pool.getActiveBullets().isEmpty());
        spawner.update(0.125);
        assertEquals(1, pool.getActiveBullets().size());
        assertEquals(1, spawner.getShotsFired());

        spawner.update(0.5);
        assertEquals(3, pool.getActiveBullets().size());
        assertTrue(spawner.isInCooldown());
        spawner.update(0.25);
        assertEquals(3, pool.getActiveBullets().size());
        assertTrue(spawner.isInCooldown());
        spawner.update(0.25);
        assertFalse(spawner.isInCooldown());
        spawner.update(0.25);
        assertEquals(4, pool.getActiveBullets().size());
    }

    @Test
    void disabledSpawnerCannotFireAndRestartClearsPartialTime() {
        BulletSpawner spawner = spawner(1, 0, 0, 0, 3);
        spawner.update(0.0625);
        spawner.stop();
        spawner.update(1);
        assertTrue(pool.getActiveBullets().isEmpty());

        spawner.start();
        spawner.update(0.0625);
        assertTrue(pool.getActiveBullets().isEmpty());
        spawner.update(0.0625);
        assertEquals(1, pool.getActiveBullets().size());
    }

    @Test
    void fanUsesBothEdgesAndTheBaseHeading() {
        BulletSpawner spawner = spawner(3, 90, 0, 0, 1);
        spawner.update(0.125);
        pool.updateAll(1);
        double diagonal = 100 / Math.sqrt(2);
        assertEquals(3, pool.getActiveBullets().size());
        assertPosition(0, diagonal, -diagonal);
        assertPosition(1, 100, 0);
        assertPosition(2, diagonal, diagonal);
    }

    @Test
    void fullCircleDoesNotRepeatTheFirstHeading() {
        BulletSpawner spawner = spawner(4, 360, 0, 0, 1);
        spawner.update(0.125);
        pool.updateAll(1);
        assertEquals(4, pool.getActiveBullets().size());
        assertPosition(0, -100, 0);
        assertPosition(1, 0, -100);
        assertPosition(2, 100, 0);
        assertPosition(3, 0, 100);
    }

    @Test
    void singleBulletUsesTheRotatedBaseHeadingAndNullLeavesConfigIntact() {
        BulletSpawner spawner = spawner(1, 90, 0, 90, 1);
        BulletConfig config = spawner.getbConfig();
        BulletPattern pattern = spawner.getbPattern();
        spawner.setbConfig(null);
        spawner.setbPattern(null);
        assertSame(config, spawner.getbConfig());
        assertSame(pattern, spawner.getbPattern());

        spawner.update(1);
        pool.updateAll(1);
        assertEquals(90, spawner.getBaseAngle(), 1e-9);
        assertEquals(1, pool.getActiveBullets().size());
        assertPosition(0, 0, 100);
    }

    @Test
    void lockOnAimsAtThePlayerEvenWhenTheBaseHeadingPointsElsewhere() throws Exception {
        onFxThread(() -> {
            Player previousPlayer = Player.Instance;
            try {
                new Player(300, 0, 128, .0625, new BulletPool(0));
                BulletSpawner spawner = new BulletSpawner(pool, 0, 0,
                        new SpawnerConfig(90, 0, 0, 0.125, 1, 1),
                        new BulletConfig(List.of(BulletType.ENEMY_ORB1), 0, 100, 100, 0, 0, 5, false, true),
                        new BulletPattern(1, 0));
                spawner.setSoundId(null);

                spawner.update(0.125);
                pool.updateAll(1);
                assertEquals(1, pool.getActiveBullets().size());
                assertPosition(0, 100, 0);
            } finally {
                Player.Instance = previousPlayer;
            }
        });
    }

    private BulletSpawner spawner(int count, double spread, double baseAngle, double spin, int shots) {
        BulletSpawner spawner = new BulletSpawner(pool, 0, 0,
                new SpawnerConfig(baseAngle, spin, 0, 0.125, shots, 1),
                new BulletConfig(List.of(BulletType.ENEMY_ORB1), 0, 100, 100, 0, 0, 5, false, false),
                new BulletPattern(count, spread));
        spawner.setSoundId(null);
        return spawner;
    }

    private void assertPosition(int index, double x, double y) {
        Bullet bullet = pool.getActiveBullets().get(index);
        assertEquals(x, bullet.getX(), 1e-9);
        assertEquals(y, bullet.getY(), 1e-9);
    }
}
