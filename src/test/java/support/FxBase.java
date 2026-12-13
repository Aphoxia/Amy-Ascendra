package support;

import Entities.Boss;
import Entities.Player;
import Managers.GameManager;
import Managers.GameState;
import Managers.SoundManager;
import System.ParticleSystem;
import UI.CharacterScroller;
import UI.UltimateBar;
import input.KeyBoardInput;
import javafx.application.Platform;
import org.junit.jupiter.api.BeforeAll;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertTrue;

public abstract class FxBase {
    private static boolean started;

    @BeforeAll
    protected static synchronized void initJavaFx() throws InterruptedException {
        if (started) {
            return;
        }

        CountDownLatch ready = new CountDownLatch(1);
        Platform.startup(ready::countDown);
        assertTrue(ready.await(10, TimeUnit.SECONDS), "JavaFX toolkit did not start");
        started = true;
    }

    protected static void onFxThread(Runnable action) throws Exception {
        FutureTask<Void> task = new FutureTask<>(action, null);
        Platform.runLater(task);
        try {
            task.get(20, TimeUnit.SECONDS);
        } catch (ExecutionException failure) {
            if (failure.getCause() instanceof AssertionError assertion) {
                throw assertion;
            }
            throw failure;
        }
    }

    protected static void withGameState(Runnable action) throws Exception {
        onFxThread(() -> {
            Boss previousBoss = Boss.instance;
            Player previousPlayer = Player.Instance;
            CharacterScroller previousScroller = CharacterScroller.INSTANCE;
            UltimateBar previousUltimate = UltimateBar.Instance;
            try {
                action.run();
            } finally {
                resetGameState();
                Boss.instance = previousBoss;
                Player.Instance = previousPlayer;
                CharacterScroller.INSTANCE = previousScroller;
                UltimateBar.Instance = previousUltimate;
            }
        });
    }

    protected static void resetGameState() {
        KeyBoardInput input = KeyBoardInput.getInstance();
        if (input != null) {
            input.clearHeldKeys();
        }
        SoundManager.instance.stopMusic();
        ParticleSystem.INSTANCE.resetParticleSystem();
        GameManager manager = GameManager.instance;
        manager.StateChange(GameState.MENU);
        manager.GameReset();
        manager.setCantrasition(true);
        manager.getScreenShake().trigger(0, 0);
    }
}
