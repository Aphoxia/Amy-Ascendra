package UI;

import Managers.GameManager;
import Utils.Utility;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import static java.lang.Math.round;

public class GameStatUI {


    private Font Bigfont = Utility.loadFont("/Font/Pixel Game.otf",48);
    private Font Smallfont = Utility.loadFont("/Font/Pixel Game.otf",24);

    public void render(GraphicsContext gc){
        gc.save();
        gc.setFill(Color.WHITE);
        gc.setFont(Bigfont);
        String formattedScore = String.format("%09d", Math.min(GameManager.instance.getScore(),999999999));
        gc.fillText("Score : " + formattedScore,920 , 120);
        gc.setFont(Smallfont);
        String minute = String.format("%02d",Math.min(99,((int) GameManager.instance.getGameTime()) / 60));
        String second = String.format("%02d",Math.min(99,((int) GameManager.instance.getGameTime()) % 60));
        String milSecond = String.format("%02d",Math.min(99,(int) Math.round((GameManager.instance.getGameTime() % 1) * 100)));
        gc.fillText("Time :" + minute + ":" + second + ":" + milSecond , 920 ,140);
        gc.restore();
    }

}
