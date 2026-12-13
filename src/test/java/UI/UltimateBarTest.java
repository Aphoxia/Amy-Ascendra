package UI;

import Entities.Boss;
import Managers.GameManager;
import Managers.GameState;
import ProjectiesLogic.Bullet;
import ProjectiesLogic.BulletPool;
import SpriteLoader.BulletType;
import input.KeyBoardInput;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import org.junit.jupiter.api.Test;
import support.FxBase;

import static org.junit.jupiter.api.Assertions.*;

class UltimateBarTest extends FxBase {
    @Test
    void requiresFullChargeAndPlayingStateThenClearsBulletsAndExpires() throws Exception {
        withGameState(() -> {
            GameManager manager = GameManager.instance;
            manager.StateChange(GameState.MENU);
            KeyBoardInput input = new KeyBoardInput();
            input.keyPressed(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.X, false, false, false, false));
            UltimateBar ultimate = new UltimateBar();
            new CharacterScroller();
            BulletPool pool = new BulletPool(2);
            new Boss(640, 120, 1, 96, pool);
            pool.obtain().setActive(false);
            Bullet live = pool.obtain();
            live.reset(BulletType.ENEMY_ORB1, 0, 640, 300, 0, 0, 0, 0, false, 5);

            ultimate.update(59.875);
            manager.StateChange(GameState.PLAYING);
            ultimate.update(0);
            assertFalse(ultimate.isInUltimate());
            assertTrue(live.isActive());

            manager.StateChange(GameState.MENU);
            ultimate.update(0.125);
            assertFalse(ultimate.isInUltimate());
            assertTrue(live.isActive());

            manager.StateChange(GameState.PLAYING);
            ultimate.update(0);
            assertTrue(ultimate.isInUltimate());
            assertFalse(live.isActive());
            input.clearHeldKeys();

            ultimate.update(29.875);
            assertTrue(ultimate.isInUltimate());
            ultimate.update(0.125);
            assertFalse(ultimate.isInUltimate());

            ultimate.update(59.875);
            ultimate.playULTIMATE();
            assertFalse(ultimate.isInUltimate());
            ultimate.update(0.125);
            ultimate.playULTIMATE();
            assertTrue(ultimate.isInUltimate());
            ultimate.resetUltBar();
            assertFalse(ultimate.isInUltimate());
        });
    }
}
