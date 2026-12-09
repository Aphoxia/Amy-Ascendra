package System;

import Entities.Boss;
import Entities.Player;
import Managers.GameManager;
import Managers.GameState;
import ProjectiesLogic.BulletPool;
import Utils.Settings;
import input.KeyBoardInput;
import javafx.animation.Interpolator;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import org.junit.jupiter.api.Test;
import support.FxBase;

import static org.junit.jupiter.api.Assertions.*;

class GameplayRulesTest extends FxBase {
    @Test
    void restartPlaysTheOpeningAndBossAtZeroHpWinsExactlyOnce() throws Exception {
        withGameState(() -> {
            GameManager manager = GameManager.instance;
            manager.GameReset();
            manager.StateChange(GameState.PLAYING);
            Boss boss = new Boss(640, 120, 1, 96, new BulletPool(0));

            boss.resetBoss();
            assertFalse(boss.isAlive());
            boss.update(4.875);
            assertFalse(boss.isAlive());
            boss.update(0.125);
            assertTrue(boss.isAlive());

            boss.setHp(0);
            boss.update(0);
            assertEquals(GameState.WIN, manager.getGameState());
            assertFalse(boss.isAlive());
            boss.update(0);
            assertEquals(90_000, manager.getScore());
        });
    }

    @Test
    void bossChangesPhaseOnlyAfterCrossingEachHealthThreshold() throws Exception {
        withGameState(() -> {
            GameManager manager = GameManager.instance;
            manager.GameReset();
            Boss boss = new Boss(640, 120, 1, 96, new BulletPool(0));

            boss.setHp(Settings.BOSSHP * 70 / 100);
            boss.update(0);
            assertEquals(0, manager.getScore());

            boss.setHp(boss.getHp() - 1);
            boss.update(0);
            assertEquals(20_000, manager.getScore());

            boss.setHp(Settings.BOSSHP * 30 / 100);
            boss.update(0);
            assertEquals(20_000, manager.getScore());

            boss.setHp(boss.getHp() - 1);
            boss.update(0);
            assertEquals(50_000, manager.getScore());
        });
    }

    @Test
    void bossUsesItsInterpolatorAndRandomDestinationsStayFarEnoughAway() throws Exception {
        withGameState(() -> {
            Boss boss = new Boss(640, 120, 1, 96, new BulletPool(0));
            boss.moveTo(740, 220, 1, Interpolator.LINEAR);
            boss.update(0.25);
            assertEquals(665, boss.getx(), 1e-9);
            assertEquals(145, boss.gety(), 1e-9);
            boss.update(0.75);
            assertEquals(740, boss.getx(), 1e-9);
            assertEquals(220, boss.gety(), 1e-9);

            for (int attempt = 0; attempt < 20; attempt++) {
                boss.setX(640);
                boss.setY(200);
                boss.moveToRandom(0);
                assertTrue(Math.hypot(boss.getx() - 640, boss.gety() - 200) >= 100);
                assertTrue(boss.getx() >= 440 && boss.getx() <= 840);
                assertTrue(boss.gety() >= 60 && boss.gety() <= 310);
            }
        });
    }

    @Test
    void movementClampsInTheSameFrameAndNegativeHealthEndsTheGame() throws Exception {
        withGameState(() -> {
            GameManager manager = GameManager.instance;
            manager.StateChange(GameState.PLAYING);
            KeyBoardInput input = new KeyBoardInput();
            Player player = new Player(909, 1, 128, .0625, new BulletPool(0));

            input.keyPressed(keyDown(KeyCode.D));
            input.keyPressed(keyDown(KeyCode.W));
            player.update(0.1);
            assertEquals(910, player.getx(), 1e-9);
            assertEquals(0, player.gety(), 1e-9);

            player.setHitpoint(-1);
            player.update(0);
            assertEquals(GameState.GAMEOVER, manager.getGameState());
        });
    }

    @Test
    void playerUsesFocusSpeedWhenShiftIsHeld() throws Exception {
        withGameState(() -> {
            KeyBoardInput input = new KeyBoardInput();
            Player player = new Player(640, 540, 128, .0625, new BulletPool(0));
            input.keyPressed(keyDown(KeyCode.D));
            player.update(0.125);
            assertEquals(37.5, player.getx() - 640, 1e-9);

            player.setX(640);
            input.keyPressed(keyDown(KeyCode.SHIFT));
            player.update(0.125);
            assertEquals(18.75, player.getx() - 640, 1e-9);
        });
    }

    private static KeyEvent keyDown(KeyCode key) {
        return new KeyEvent(KeyEvent.KEY_PRESSED, "", "", key, false, false, false, false);
    }
}
