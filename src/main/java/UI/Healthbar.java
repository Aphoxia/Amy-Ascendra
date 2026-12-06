package UI;

import Entities.Boss;
import Entities.Player;
import Utils.Utility;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import Utils.Settings;

public class Healthbar {

    private Image hpBar = Utility.loadSprite("Images/HealthBar/HealthBar.png");
    private Image hpBarBorder = Utility.loadSprite("Images/HealthBar/HealthBarBorder.png");
    public void render(GraphicsContext gc){
        double hitpoint = Boss.instance.getHpPercent();
        double playerhitPoint = Player.Instance.getHitpointPercent();
        //System.out.println(playerhitPoint);

        gc.save();

        gc.setFill(Color.WHITE);
        gc.fillRect(320,10,640 * hitpoint , 3);

        double Posx = 920;
        double Posy = 150;
        gc.translate(Posx,Posy);
        gc.drawImage(hpBar,0,0,1400 * playerhitPoint,254,0,0,350 * playerhitPoint ,63);
        gc.drawImage(hpBarBorder ,0,0,350,63);


        gc.restore();
    }
}
