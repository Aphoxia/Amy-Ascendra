package UI;

import Entities.Player;
import Managers.GameManager;
import Managers.SoundManager;
import Utils.Settings;
import Utils.Utility;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class GameOverScreen {
    private double elapsed;
    private boolean Songplayed;
    private Image sprite = Utility.loadSprite("Images/Player/AmyLoseSprite.png");

    public GameOverScreen(){
        elapsed = 0;
    }
    public void render(GraphicsContext gc){
        gc.save();
        gc.setImageSmoothing(false);

        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, Settings.HORIZONTAL_RESOLUTION, Settings.VERTICAL_RESOLUTION);
        gc.drawImage(sprite, Player.Instance.getx() - 64 ,Player.Instance.gety() - 64,128,128);
        gc.restore();

    }
    public void update(double dt){
        elapsed += dt;
        updateLogic(dt);

    }

    public void updateLogic(double dt){
        if (elapsed >= 3 && !Songplayed){
            SoundManager.instance.playMusic("Sound/Music/GameOverSong.wav");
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
