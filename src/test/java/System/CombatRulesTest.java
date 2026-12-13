package System;

import Entities.Boss;
import Entities.Player;
import Managers.GameManager;
import Managers.GameState;
import PrefabPattern.BaseSpawner;
import ProjectiesLogic.Bullet;
import ProjectiesLogic.BulletConfig;
import ProjectiesLogic.BulletPattern;
import ProjectiesLogic.BulletPool;
import ProjectiesLogic.SpawnerConfig;
import SpriteLoader.BulletType;
import UI.CharacterScroller;
import UI.UltimateBar;
import Utils.Settings;
import input.KeyBoardInput;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import support.FxBase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CombatRulesTest extends FxBase {
    @ParameterizedTest
    @CsvSource({"false,1", "true,2"})
    void playerTakesOneHitUntilTheInvulnerabilityWindowEnds(boolean powered, double protection) throws Exception {
        withGameState(() -> {
            UltimateBar ultimate = new UltimateBar();
            new KeyBoardInput();
            Player player = new Player(640, 540, 128, .0625, new BulletPool(0));
            if (powered) {
                new Boss(640, 120, 1, 96, new BulletPool(0));
                activateUltimate(ultimate);
            }
            BulletPool enemies = new BulletPool(4);
            Bullet inactive = shot(enemies, 640, 540);
            inactive.setActive(false);
            Bullet miss = shot(enemies, 646.5, 540);
            Bullet hit = shot(enemies, 646.3, 540);
            Bullet nextHit = shot(enemies, 640, 540);

            CollisionSystem.CheckPlayerHit(enemies, player);

            assertEquals(Settings.PLAYERHITPOINT - 1, player.getHitpoint());
            assertFalse(hit.isActive());
            assertTrue(miss.isActive());
            assertTrue(nextHit.isActive());
            assertEquals(protection, player.getInvincibleElapse(), 1e-9);

            player.update(protection - 0.125);
            CollisionSystem.CheckPlayerHit(enemies, player);
            assertEquals(Settings.PLAYERHITPOINT - 1, player.getHitpoint());
            assertTrue(nextHit.isActive());

            player.update(0.125);
            CollisionSystem.CheckPlayerHit(enemies, player);
            assertEquals(Settings.PLAYERHITPOINT - 2, player.getHitpoint());
            assertFalse(nextHit.isActive());
        });
    }

    @ParameterizedTest
    @CsvSource({"false,15,5", "true,30,10"})
    void bossOnlyTakesDamageAndAwardsPointsForActiveHitsOnceVulnerable(
            boolean powered, int damage, int points) throws Exception {
        withGameState(() -> {
            GameManager.instance.GameReset();
            UltimateBar ultimate = new UltimateBar();
            new KeyBoardInput();
            Boss boss = new Boss(640, 120, 1, 96, new BulletPool(0));
            if (powered) activateUltimate(ultimate);
            BulletPool bullets = new BulletPool(3);
            Bullet hit = shot(bullets, 640, 120);
            Bullet miss = shot(bullets, 700, 120);
            shot(bullets, 640, 120).setActive(false);

            CollisionSystem.CheckBossHit(bullets, boss);
            assertEquals(Settings.BOSSHP, boss.getHp());
            assertEquals(0, GameManager.instance.getScore());
            assertTrue(hit.isActive());

            boss.setAlive(true);
            CollisionSystem.CheckBossHit(bullets, boss);
            CollisionSystem.CheckBossHit(bullets, boss);
            assertEquals(Settings.BOSSHP - damage, boss.getHp());
            assertEquals(points, GameManager.instance.getScore());
            assertFalse(hit.isActive());
            assertTrue(miss.isActive());
        });
    }

    @Test
    void onlyActiveCollidableSpawnersCanDamageThePlayer() throws Exception {
        withGameState(() -> {
            new UltimateBar();
            Player player = new Player(640, 540, 128, .0625, new BulletPool(0));
            BaseSpawner obstacle = new BaseSpawner(640, 540, 32, 1, new BulletPool(0), true, null, 0,
                    new BulletConfig(List.of(), 0, 0, 0, 0, 0, 1, false, false),
                    new BulletPattern(1, 0), new SpawnerConfig(0, 0, 0, 999, 1, 1));

            CollisionSystem.CheckPlayerHitObject(obstacle, player);
            assertEquals(Settings.PLAYERHITPOINT, player.getHitpoint());

            obstacle.StartObject();
            obstacle.setCanHit(false);
            CollisionSystem.CheckPlayerHitObject(obstacle, player);
            assertEquals(Settings.PLAYERHITPOINT, player.getHitpoint());

            obstacle.setCanHit(true);
            CollisionSystem.CheckPlayerHitObject(obstacle, player);
            CollisionSystem.CheckPlayerHitObject(obstacle, player);
            assertEquals(Settings.PLAYERHITPOINT - 1, player.getHitpoint());
        });
    }

    private static void activateUltimate(UltimateBar ultimate) {
        new CharacterScroller();
        GameManager.instance.StateChange(GameState.PLAYING);
        ultimate.update(60);
        ultimate.playULTIMATE();
        assertTrue(ultimate.isInUltimate());
    }

    private static Bullet shot(BulletPool pool, double x, double y) {
        Bullet bullet = pool.obtain();
        bullet.reset(BulletType.ENEMY_ORB1, 0, x, y, 0, 0, 0, 0, false, 5);
        return bullet;
    }
}
