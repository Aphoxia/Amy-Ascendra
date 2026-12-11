package UI;


import Managers.SoundManager;
import Utils.Settings;
import Utils.Utility;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

import static java.lang.Math.sin;


public class MainMenu {


    private boolean SongPlayed;
    private Font Bigfont = Utility.loadFont("/Font/Pixel Game.otf",128);
    private Font Midfont = Utility.loadFont("/Font/Pixel Game.otf",48);
    private Image EdgeGradient = Utility.loadSprite("Images/UltBar/EdgeGradient.png");

    private double elapsed;

    public void update(double dt){
        if(!SongPlayed){
            SoundManager.instance.playMusic("Sound/Music/MenuSong.wav");
            SongPlayed = true;
        }
        elapsed += dt;
    }

    public MainMenu(){
        SongPlayed = false;
        elapsed = 0;
    }

    public void render(GraphicsContext gc){
        gc.save();
        gc.setFill(Color.BLACK);
        gc.fillRect(0,0,1280, 720);

        gc.setFont(Bigfont);
        gc.setFill(Color.WHITE);
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("AMY ASCENDRA",640,200);
        gc.setFont(Midfont);
        gc.fillText("- Press Z to continue -" , 640 , 600 + sin(elapsed / 2 * Math.PI) * 5);

        gc.setGlobalAlpha(sin(elapsed / 2 * Math.PI) * 0.5  + 0.5);
        gc.drawImage(EdgeGradient,0,0,1280,720);
        gc.restore();

    }

    public void reset() {
        SongPlayed = false;
        elapsed = 0;
    }
}
