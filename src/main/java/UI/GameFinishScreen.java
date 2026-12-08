package UI;

import Managers.GameManager;
import Utils.Utility;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;



import static java.lang.Math.min;
import static java.lang.Math.sin;

public class GameFinishScreen {
    public static GameFinishScreen INSTANCE = new GameFinishScreen();
    private double elapsed = 0;
    private boolean start;
    private Font Bigfont = Utility.loadFont("/Font/Pixel Game.otf",96);
    private Font Smallfont = Utility.loadFont("/Font/Pixel Game.otf",24);
    private Font Tinyfont = Utility.loadFont("/Font/Pixel Game.otf",12);

    private Image GameWin = Utility.loadSprite("Images/Other/WINSprite.png");

    public void reset(){
        elapsed = 0;
        start = false;
    }

    public void update(double dt){
        if (!start) return;
        elapsed += dt;
    }

    public void start(){
        start = true;
    }

    public void render(GraphicsContext gc){
        double slider = min(elapsed,2) * .5;
        double animationcurve = Utility.easeOutCubic(slider);
        gc.save();
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFont(Bigfont);
        gc.setFill(Color.BLACK);
        gc.fillRect((640 - 125) , -251 + ((360 - 125 + 250) * animationcurve) , 250, 250);
        gc.setStroke(Color.WHITE);
        gc.setLineWidth(2.0);
        gc.strokeRect(640 - 125 + 0.5, -251 + ((360 - 125 + 250) * animationcurve) + 0.5, 249, 249);
        gc.setFill(Color.WHITE);
        switch (GameManager.getInstance().getGameState()) {
            case GAMEOVER -> {
                gc.fillText("GAME OVER", 640, -346 + (360 - 200 + 346) * animationcurve);
            }
            case WIN -> {
                gc.drawImage(GameWin, 640 - 125 ,- 346 + (300 - 200 + 346) * animationcurve ,250,248 / 4);
            }

        }


        gc.setFont(Smallfont);
        String formattedScore = String.format("%09d", Math.min(GameManager.instance.getScore(),999999999));
        gc.fillText("Score : " + formattedScore,640 - 30 , -250 + ((390 - 125 + 250) * animationcurve) + 0.5);

        String minute = String.format("%02d",Math.min(99,((int) GameManager.instance.getGameTime()) / 60));
        String second = String.format("%02d",Math.min(99,((int) GameManager.instance.getGameTime()) % 60));
        String milSecond = String.format("%02d",Math.min(99,(int) Math.round((GameManager.instance.getGameTime() % 1) * 100)));
        gc.fillText("Time :" + minute + ":" + second + ":" + milSecond , 640 - 45 ,-250 + ((420 - 125 + 250) * animationcurve));

        gc.setGlobalAlpha(slider);
        double offset = sin(Math.PI * elapsed) * 4;
        switch (GameManager.getInstance().getGameState()) {
            case GAMEOVER -> {
            gc.fillText("- Press Z to Retry - ", 640, 540 + offset);
            gc.setFont(Tinyfont);
            gc.fillText("- Press X to Return to TitleScreen - ", 640, 550 + offset);
            }
            case WIN -> {
                gc.fillText("- Press X to Return to TitleScreen - ", 640, 540 + offset);
            }
        }


        gc.restore();

    }


}
