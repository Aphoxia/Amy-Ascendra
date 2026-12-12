package ProjectiesLogic;

import SpriteLoader.BulletType;
import System.ParticleSystem;
import org.junit.jupiter.api.Test;
import support.FxBase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BulletPoolTest extends FxBase {
    @Test
    void startsWithReservedBulletsAndCanGrowPastCapacity() {
        BulletPool pool = new BulletPool(1);
        assertEquals(1, pool.getFreeBullets().size());
        assertTrue(pool.getActiveBullets().isEmpty());

        Bullet first = pool.obtain();
        Bullet second = pool.obtain();
        assertNotSame(first, second);
        assertEquals(List.of(first, second), pool.getActiveBullets());
        assertTrue(pool.getFreeBullets().isEmpty());
    }

    @Test
    void recyclesExpiredBulletAndUpdatesTheSwappedBulletExactlyOnce() {
        BulletPool pool = new BulletPool(3);
        Bullet first = spawn(pool, 0, 5);
        Bullet expired = spawn(pool, 0, 0.5);
        Bullet last = spawn(pool, 100, 5);

        pool.updateAll(1);

        assertEquals(List.of(first, last), pool.getActiveBullets());
        assertEquals(1, pool.getFreeBullets().size());
        assertEquals(100, last.getX(), 1e-9);
        assertSame(expired, pool.obtain());
    }

    @Test
    void recyclesAnAlreadyInactiveBulletSwappedIntoTheCurrentIndex() {
        BulletPool pool = new BulletPool(3);
        Bullet expired = spawn(pool, 0, 0.5);
        Bullet live = spawn(pool, 0, 5);
        Bullet last = spawn(pool, 0, 5);
        last.setActive(false);

        pool.updateAll(1);

        assertEquals(List.of(live), pool.getActiveBullets());
        assertEquals(2, pool.getFreeBullets().size());
        assertTrue(pool.getFreeBullets().containsAll(List.of(expired, last)));
    }

    @Test
    void clearAllContinuesPastAnAlreadyInactiveBullet() {
        BulletPool pool = new BulletPool(3);
        Bullet first = spawn(pool, 0, 10);
        Bullet inactive = spawn(pool, 0, 10);
        Bullet last = spawn(pool, 0, 10);
        inactive.setActive(false);

        pool.clearAll();

        assertFalse(first.isActive());
        assertFalse(last.isActive());
        pool.updateAll(0);
        assertEquals(3, pool.getFreeBullets().size());
    }

    @Test
    void clearingALargeWaveWorksWhenTheReservedFlashPoolIsExhausted() throws Exception {
        onFxThread(() -> {
            ParticleSystem particles = ParticleSystem.INSTANCE;
            particles.resetParticleSystem();
            BulletPool pool = new BulletPool(1001);
            for (int i = 0; i < 1001; i++) {
                Bullet bullet = pool.obtain();
                bullet.reset(BulletType.ENEMY_ORB1, 0, 640, 300, 0, 0, 0, 0, false, 5);
            }

            try {
                pool.clearAll();
                pool.updateAll(0);
                assertEquals(1001, pool.getFreeBullets().size());
            } finally {
                particles.resetParticleSystem();
            }
        });
    }

    private static Bullet spawn(BulletPool pool, double speed, double lifetime) {
        Bullet bullet = pool.obtain();
        // Off-screen position keeps clearAll focused on recycling and deactivation.
        bullet.reset(BulletType.ENEMY_ORB1, 0, 0, 0, speed, 0, 0, 0, false, lifetime);
        return bullet;
    }
}
