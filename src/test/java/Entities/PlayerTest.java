package Entities;

import ProjectiesLogic.BulletPool;
import input.KeyBoardInput;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import org.junit.jupiter.api.Test;
import support.FxBase;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest extends FxBase {
    @Test
    void holdingFireProducesAVolleyAfterInitializationAndReleasingStopsFurtherVolleys() throws Exception {
        withGameState(() -> {
            KeyBoardInput input = new KeyBoardInput();
            BulletPool bullets = new BulletPool(0);
            Player player = new Player(640, 540, 128, .0625, bullets);
            // Discard the startup volley before checking input in subsequent updates.
            player.update(0.125);
            bullets.clearAll();
            bullets.updateAll(0);
            player.update(0.125);
            assertTrue(bullets.getActiveBullets().isEmpty());

            input.keyPressed(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.Z, false, false, false, false));
            player.update(0.125);
            player.update(0.125);
            player.update(0.125);
            assertEquals(3, bullets.getActiveBullets().size());

            input.keyReleased(new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.Z, false, false, false, false));
            player.update(0);
            player.update(0.125);
            player.update(0.125);
            assertEquals(3, bullets.getActiveBullets().size());
        });
    }
}
