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

class BoundSpawnerTest {
    @ParameterizedTest
    @CsvSource({
            "325,100,-100,0,950,100",
            "955,100,100,0,330,100",
            "500,-45,0,-100,500,760",
            "500,765,0,100,500,-40"
    })
    void wrapsEveryEdgeAndSynchronizesTheFiringPosition(
            double x, double y, double vx, double vy, double expectedX, double expectedY) {
        BoundSpawner spawner = create(x, y, vx, vy);
        spawner.StartObject();
        spawner.update(0.1);

        assertPosition(spawner, expectedX, expectedY);
        spawner.ResetMove();
        assertPosition(spawner, x, y);
    }

    @Test
    void movesInsideTheArenaOnlyWhenActive() {
        BoundSpawner spawner = create(500, 100, 100, 0);
        spawner.update(0.1);
        assertPosition(spawner, 500, 100);
        spawner.StartObject();
        spawner.update(0.1);
        assertPosition(spawner, 510, 100);
    }

    private static BoundSpawner create(double x, double y, double vx, double vy) {
        return new BoundSpawner(x, y, 16, .5, new BulletPool(0), false, null, 0,
                new BulletConfig(List.of(), 0, 0, 0, 0, 0, 1, false, false),
                new BulletPattern(1, 0), new SpawnerConfig(0, 0, 0, 999, 1, 1), vx, vy);
    }

    private static void assertPosition(BoundSpawner spawner, double x, double y) {
        assertEquals(x, spawner.getx(), 1e-9);
        assertEquals(y, spawner.gety(), 1e-9);
        assertEquals(x, spawner.getBulletSpawner().getX(), 1e-9);
        assertEquals(y, spawner.getBulletSpawner().getY(), 1e-9);
    }
}
