package UI;

import Utils.Utility;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
public class CharacterScroller {

    public static CharacterScroller INSTANCE;

    private boolean Active;
    private double elapsed;
    private double duration = 2;

    private final Image AmyImage = Utility.loadSprite("Images/Other/AmyScrollerSprite.png");
    private final Image ConstellaImage = Utility.loadSprite("Images/Other/ConstellaScrollerSprite.png");
    private Image currentImage;
    private double xPos;
    private double yPos;

    public CharacterScroller(){
        elapsed = 0;
        Active = false;
        currentImage = null;
        INSTANCE = this;
    }

    public void play(ScrollerType scrollerType){
        elapsed = 0;
        Active = true;
        currentImage = (scrollerType == ScrollerType.AMY) ? AmyImage : ConstellaImage;
        xPos = 640 - 250 + 200;
        yPos = 0;
    }
    public void render(GraphicsContext gc){
        if (!Active || currentImage == null) return;
        gc.save();
        double fade = Utility.fadeCurve(elapsed);
        gc.setGlobalAlpha(2 * fade * .7);
        gc.drawImage(currentImage,xPos,yPos,500,605);
        gc.restore();
    }

    public void update(double dt){
        if (!Active) return;
        elapsed += dt;
        yPos  += (dt * 150);
        if (elapsed >= duration){
            Active = false;
        }
    }
}
