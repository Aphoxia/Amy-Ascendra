package UI;

import Entities.Player;
import Managers.GameManager;
import Managers.SoundManager;
import Utils.Settings;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class GameWinScreen {
    public static GameWinScreen INSTANCE = new GameWinScreen();
    private double elapsed;
    private boolean Songplayed;

    public GameWinScreen(){
        elapsed = 0;
    }
    public void render(GraphicsContext gc){

    }
    public void update(double dt){
        elapsed += dt;
        updateLogic(dt);

    }

    public void updateLogic(double dt){
        if (elapsed >= 3 && !Songplayed){
            SoundManager.instance.playMusic("Sound/Music/WinningSong.wav");
            Songplayed = true;
            GameManager.instance.setCantrasition(true);
            GameFinishScreen.INSTANCE.start();
        }
    }

    public void reset(){
        Songplayed = false;
        elapsed = 0;
    }
}
