package input;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KeyBoardInputTest {
    @Test
    void pressAndReleaseUpdateOnlyTheAffectedKey() {
        KeyBoardInput input = new KeyBoardInput();
        press(input, KeyCode.Z);
        press(input, KeyCode.X);
        assertTrue(input.isHeld(KeyCode.Z));

        input.keyReleased(new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.Z, false, false, false, false));
        assertFalse(input.isHeld(KeyCode.Z));
        assertTrue(input.isHeld(KeyCode.X));
    }

    @Test
    void clearingKeysResetsTheInputAndNullIsNeverHeld() {
        KeyBoardInput input = new KeyBoardInput();
        assertSame(input, KeyBoardInput.getInstance());
        press(input, KeyCode.Z);
        press(input, KeyCode.X);

        input.clearHeldKeys();

        assertFalse(input.isHeld(KeyCode.Z));
        assertFalse(input.isHeld(KeyCode.X));
        assertFalse(input.isHeld(null));
    }

    private static void press(KeyBoardInput input, KeyCode code) {
        input.keyPressed(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", code, false, false, false, false));
    }
}
