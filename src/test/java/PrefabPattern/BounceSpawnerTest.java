package PrefabPattern;

import ProjectiesLogic.BulletConfig;
import ProjectiesLogic.BulletPattern;
import ProjectiesLogic.BulletPool;
import ProjectiesLogic.SpawnerConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BounceSpawnerTest {
    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "left, 380, 300, -100, 0, 370, 300",
            "right, 900, 300, 100, 0, 910, 300",
            "top, 600, 10, 0, -100, 600, 0",
            "bottom, 600, 710, 0, 100, 600, 720"
    })
    void crossingAnyWallClampsPositionAndReversesTheAffectedAxis(
            String edge, double x, double y, double vx, double vy, double wallX, double wallY) {
        BounceSpawner spawner = create(x, y, vx, vy);

        spawner.update(0.2);
        assertPosition(spawner, wallX, wallY);
        spawner.update(0.1);
        assertPosition(spawner, x, y);

        spawner.ResetMove();
        assertPosition(spawner, x, y);
        spawner.update(0.1);
        assertPosition(spawner, wallX, wallY);
    }

    @Test
    void spawningOutsideWhileHeadingInwardDoesNotTrapTheSpawner() {
        BounceSpawner spawner = create(300, 300, 100, 0);
        spawner.update(0.1);
        assertPosition(spawner, 370, 300);
        spawner.update(0.1);
        assertPosition(spawner, 380, 300);
    }

    private static void assertPosition(BounceSpawner spawner, double x, double y) {
        assertEquals(x, spawner.getx(), 1e-9);
        assertEquals(y, spawner.gety(), 1e-9);
        assertEquals(x, spawner.getBulletSpawner().getX(), 1e-9);
        assertEquals(y, spawner.getBulletSpawner().getY(), 1e-9);
    }

    private static BounceSpawner create(double x, double y, double vx, double vy) {
        BounceSpawner spawner = new BounceSpawner(x, y, 16, .5, new BulletPool(0), false, null, 0,
                new BulletConfig(List.of(), 0, 0, 0, 0, 0, 1, false, false),
                new BulletPattern(1, 0), new SpawnerConfig(0, 0, 0, 999, 1, 1), vx, vy);
        spawner.StartObject();
        return spawner;
    }
}
