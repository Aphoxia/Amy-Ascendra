package PrefabPattern;

import ProjectiesLogic.BulletConfig;
import ProjectiesLogic.BulletPattern;
import ProjectiesLogic.BulletPool;
import ProjectiesLogic.SpawnerConfig;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SpeedSpawnerTest {
    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "right, 900, 100, 1000, 0",
            "left, 380, 100, -1000, 0",
            "top, 600, 10, 0, -1000",
            "bottom, 600, 710, 0, 1000"
    })
    void leavingAnyEdgeDeactivatesTheSpawnerAndRestoresItsOrigin(
            String edge, double x, double y, double vx, double vy) {
        SpeedSpawner spawner = new SpeedSpawner(x, y, 16, .5, new BulletPool(0), false, null, 0,
                new BulletConfig(List.of(), 0, 0, 0, 0, 0, 1, false, false),
                new BulletPattern(1, 0), new SpawnerConfig(0, 0, 0, 999, 1, 1), vx, vy);
        spawner.StartObject();
        spawner.update(0.1);
        assertTrue(spawner.isActive());
        assertEquals(x + 0.1 * vx, spawner.getx(), 1e-9);
        assertEquals(y + 0.1 * vy, spawner.gety(), 1e-9);

        spawner.update(0.2);
        assertFalse(spawner.isActive());
        assertEquals(x, spawner.getx(), 1e-9);
        assertEquals(y, spawner.gety(), 1e-9);
        assertEquals(x, spawner.getBulletSpawner().getX(), 1e-9);
        assertEquals(y, spawner.getBulletSpawner().getY(), 1e-9);
    }
}
