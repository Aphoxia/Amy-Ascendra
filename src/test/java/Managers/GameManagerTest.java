package Managers;

import input.KeyBoardInput;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class GameManagerTest {
    private GameManager manager;
    private KeyBoardInput input;

    @BeforeEach
    void setUp() {
        input = new KeyBoardInput();
        manager = new GameManager();
    }

    @AfterEach
    void clearKeys() {
        input.clearHeldKeys();
    }

    @Test
    void startsInMenuAndOnlyCountsPlayingTime() {
        assertEquals(GameState.MENU, manager.getGameState());
        manager.update(1);
        assertEquals(0, manager.getGameTime(), 1e-9);

        manager.StateChange(GameState.PLAYING);
        manager.update(0.5);
        manager.StateChange(GameState.WIN);
        manager.update(1);
        assertEquals(0.5, manager.getGameTime(), 1e-9);
    }

    @Test
    void resetClearsScoreAndTime() {
        manager.StateChange(GameState.PLAYING);
        manager.update(2);
        manager.Score = 500;

        manager.GameReset();

        assertEquals(0, manager.getScore());
        assertEquals(0, manager.getGameTime(), 1e-9);
    }

    @Test
    void immediateStateChangeAndSameStateTransitionHaveDistinctEffects() {
        manager.StateChange(GameState.WIN);
        assertEquals(GameState.WIN, manager.getGameState());

        manager.StateTransition(GameState.WIN);
        manager.update(0.5);
        assertEquals(GameState.WIN, manager.getGameState());
        assertEquals(0, manager.getTransitiontime(), 1e-9);
    }

    @ParameterizedTest
    @EnumSource(value = GameState.class, names = {"GAMEOVER", "WIN"})
    void returnToMenuWaitsForTheUnlockAndFadeMidpoint(GameState result) {
        manager.StateChange(result);
        manager.setCantrasition(false);
        press(KeyCode.X);
        manager.update(0.5);
        assertEquals(0, manager.getTransitiontime(), 1e-9);

        manager.setCantrasition(true);
        manager.update(0.5);
        assertFalse(manager.isCantrasition());
        assertEquals(result, manager.getGameState());
        assertEquals(0.5, manager.getTransitiontime(), 1e-9);
        manager.update(0.5);
        assertEquals(result, manager.getGameState());
        manager.update(0.25);
        assertEquals(GameState.MENU, manager.getGameState());
    }

    @Test
    void retryLocksOtherInputDuringTheFirstHalfOfTheTransition() {
        manager.StateChange(GameState.GAMEOVER);
        press(KeyCode.Z);
        manager.update(0.25);
        assertFalse(manager.isCantrasition());
        input.clearHeldKeys();
        press(KeyCode.X);
        manager.update(0.25);

        assertEquals(GameState.GAMEOVER, manager.getGameState());
        assertEquals(0.5, manager.getTransitiontime(), 1e-9);
    }

    @Test
    void aTickThatCrossesTheEntireFadeStillReturnsToMenu() {
        manager.StateChange(GameState.GAMEOVER);
        press(KeyCode.X);
        manager.update(2.5);

        assertEquals(GameState.MENU, manager.getGameState());
        assertEquals(0, manager.getTransitiontime(), 1e-9);
    }

    private void press(KeyCode code) {
        input.keyPressed(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", code, false, false, false, false));
    }
}
