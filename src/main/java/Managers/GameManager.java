package Managers;

import input.KeyBoardInput;
import javafx.scene.input.KeyCode;
import main.Game;
import System.ScreenShake;

public class GameManager {

    public static final GameManager instance = new GameManager();
    private final ScreenShake screenShake = new ScreenShake();

    private GameState gameState;
    private GameState nextState;

    public int Score;


    private double timer;

    private static final double TRANSITION_DURATION = 2;
    private double transitiontime = 0;
    private boolean Cantrasition;
    private boolean startTransition;

    public GameManager() {
        gameState = GameState.MENU;
        timer = 0;
        startTransition = false;
        Cantrasition = true;
    }

    public void update(double dt){


        switch (gameState) {
            case GameState.MENU: {


                if (KeyBoardInput.getInstance().isHeld(KeyCode.Z)) {
                    StateTransition(GameState.PLAYING);
                    setCantrasition(false);


                }
                break;
            }
            case GameState.PLAYING: {
                timer += dt;
                break;
            }

            case GameState.GAMEOVER: {
                if (KeyBoardInput.getInstance().isHeld(KeyCode.Z) && Cantrasition) {
                    StateTransition(GameState.PLAYING);
                    setCantrasition(false);

                }
                if (KeyBoardInput.getInstance().isHeld(KeyCode.X) && Cantrasition) {
                    StateTransition(GameState.MENU);
                    setCantrasition(false);
                }
                break;
            }

            case GameState.WIN: {
                if (KeyBoardInput.getInstance().isHeld(KeyCode.X) && Cantrasition) {
                    StateTransition(GameState.MENU);
                    setCantrasition(false);
                }
                break;
            }
        }

        if (startTransition) {
            transitiontime += dt;
            if (transitiontime > TRANSITION_DURATION / 2 && gameState != nextState) {
                if (nextState == GameState.PLAYING) {
                    Game.INSTANCE.resetGame();
                }
                SoundManager.instance.stopMusic();
                gameState = nextState;
            }
            if (transitiontime >= TRANSITION_DURATION) {
                startTransition = false;
                transitiontime = 0;
            }
        }

        //TEST
//        if (gameState == GameState.PLAYING && KeyBoardInput.getInstance().isHeld(KeyCode.C)){
//            Game.INSTANCE.resetGame();
//            gameState = GameState.MENU;
//        }




        screenShake.update(dt);
    }
    // USE THIS IF WANT FADE
    public void StateTransition(GameState state){
        if (state == gameState || startTransition) return;
        nextState = state;
        startTransition = true;
    }

    public void StateChange(GameState state){
        nextState = state;
        gameState = state;
        startTransition = false;
        transitiontime = 0;
    }

    public void GameReset(){
        timer = 0;
        Score = 0;

    }

    public static GameManager getInstance() {
        return instance;
    }

    public ScreenShake getScreenShake() {
        return screenShake;
    }

    public double getGameTime(){
        return timer;
    }

    public double getTransitiontime(){
        return transitiontime;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public GameState getGameState(){
        return gameState;
    }

    public int getScore(){
        return Score;
    }

    public void setCantrasition(boolean cantrasition) {
        Cantrasition = cantrasition;
    }


    public boolean isCantrasition() {
        return Cantrasition;
    }
}
