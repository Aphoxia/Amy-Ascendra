package UI;

import Managers.GameManager;
import Managers.GameState;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import static java.lang.Math.max;

public class ScreenFade {
    public void render(GraphicsContext gc){
        gc.save();

        double opacity = 4 * GameManager.instance.getTransitiontime() * (1 - GameManager.instance.getTransitiontime());
        gc.setGlobalAlpha(opacity * 2);
        gc.setFill(Color.BLACK);
        gc.fillRect(0,0,1280,760);

        gc.restore();
    }
}
