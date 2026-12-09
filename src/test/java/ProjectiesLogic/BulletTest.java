package ProjectiesLogic;

import SpriteLoader.BulletType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import support.FxBase;

import static org.junit.jupiter.api.Assertions.*;

class BulletTest extends FxBase {
    @Test
    void resetActivatesBulletAndUsesItsTypeForHitboxSize() {
        Bullet bullet = new Bullet();
        assertFalse(bullet.isActive());
        bullet.reset(BulletType.ENEMY_ORB1, 0, 100, 100, 0, 0, 0, 0, false, 5);
        assertTrue(bullet.isActive());
        assertEquals(100, bullet.getX(), 1e-9);
        assertEquals(100, bullet.getY(), 1e-9);
        assertEquals(4.8, bullet.getHitboxSize(), 1e-9);

        bullet.reset(BulletType.Player_Bullet1, 0, 100, 100, 0, 0, 0, 0, true, 5);
        assertEquals(12, bullet.getHitboxSize(), 1e-9);
    }

    @ParameterizedTest
    @CsvSource({"0,200,100", "90,100,200"})
    void movesAlongItsHeading(double angle, double x, double y) {
        Bullet bullet = new Bullet();
        bullet.reset(BulletType.ENEMY_ORB1, 0, 100, 100, 200, angle, 0, 0, false, 5);

        bullet.update(0.5);

        assertEquals(x, bullet.getX(), 1e-9);
        assertEquals(y, bullet.getY(), 1e-9);
    }

    @Test
    void appliesAccelerationAndTurnBeforeMoving() {
        Bullet bullet = new Bullet();
        bullet.reset(BulletType.ENEMY_ORB1, 0, 0, 0, 100, 0, 10, 90, false, 5);

        bullet.update(1);

        assertEquals(0, bullet.getX(), 1e-9);
        assertEquals(110, bullet.getY(), 1e-9);
    }

    @Test
    void expiresAtTheLifetimeStopsMovingAndCanBeReused() {
        Bullet bullet = new Bullet();
        bullet.reset(BulletType.ENEMY_ORB1, 0, 0, 0, 100, 0, 0, 0, false, 1);
        bullet.update(0.5);
        assertTrue(bullet.isActive());
        bullet.update(0.5);
        assertFalse(bullet.isActive());

        bullet.update(1);
        assertEquals(100, bullet.getX(), 1e-9);

        bullet.reset(BulletType.ENEMY_ORB1, 0, 20, 30, 100, 0, 0, 0, false, 1);
        bullet.update(0.5);
        assertTrue(bullet.isActive());
        assertEquals(70, bullet.getX(), 1e-9);
        assertEquals(30, bullet.getY(), 1e-9);
    }
}
