package UI;


import Utils.Settings;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;


public class MainMenu {


    public void update(double dt){

    }

    public void render(GraphicsContext gc){
        gc.setFill(Color.BLUE);
        gc.fillRect(0,0,1280, 720);
    }
}
