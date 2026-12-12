package PrefabPattern;

import ProjectiesLogic.BulletConfig;
import ProjectiesLogic.BulletPattern;
import ProjectiesLogic.BulletPool;
import ProjectiesLogic.SpawnerConfig;
import SpriteLoader.BulletType;
import org.junit.jupiter.api.Test;
import support.FxBase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BaseSpawnerTest extends FxBase {
    @Test
    void objectAndFiringCanBeControlledIndependently() {
        BulletPool pool = new BulletPool(1);
        BaseSpawner spawner = new BaseSpawner(0, 0, 16, 0.5, pool, false, null, 0,
                new BulletConfig(List.of(BulletType.ENEMY_ORB1), 0, 100, 100, 0, 0, 5, false, false),
                new BulletPattern(1, 0), new SpawnerConfig(0, 0, 0, 0.5, 1, 1));
        spawner.getBulletSpawner().setSoundId(null);

        assertFalse(spawner.isActive());
        spawner.update(1);
        assertTrue(pool.getActiveBullets().isEmpty());

        spawner.StopSpawn();
        spawner.StartObject();
        assertTrue(spawner.isActive());
        spawner.setX(300);
        spawner.setY(200);
        spawner.update(1);
        assertTrue(pool.getActiveBullets().isEmpty());

        spawner.StartSpawn();
        spawner.update(0.5);
        assertEquals(1, pool.getActiveBullets().size());
        assertEquals(300, pool.getActiveBullets().getFirst().getX(), 1e-9);
        assertEquals(200, pool.getActiveBullets().getFirst().getY(), 1e-9);

        spawner.StopObject();
        assertFalse(spawner.isActive());
        assertFalse(spawner.getBulletSpawner().isActive());
    }
}
