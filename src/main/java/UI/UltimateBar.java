package UI;

import Entities.Boss;
import Managers.GameManager;
import Managers.GameState;
import Managers.SoundManager;
import Sound.SoundId;
import Utils.Settings;
import Utils.Utility;
import input.KeyBoardInput;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.BlendMode;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

import static java.lang.Math.*;


public class UltimateBar {
    public static UltimateBar Instance;

    private static final double MAX_ENERGY = 60;
    private static final double DURATION = 30;
    private static final double CHARGE_PER_SECOND = Settings.PLAYERULTGAIN;

    private double energy;
    private double elapsed;
    private boolean active;

    //SPRITE
    private Image[] UltAnimation = new Image[60];
    private Image UltBar = Utility.loadSprite("Images/UltBar/UltimateBar.png");
    private Image UltBarBorder = Utility.loadSprite("Images/UltBar/UltimateBarBorder.png");
    private Image UltBarDetail = Utility.loadSprite("Images/UltBar/UltimateBarDetail.png");
    private Image UltBarText = Utility.loadSprite("Images/UltBar/UltimateBarText.png");
    private Image UltDetail1 = new Image(
            UltimateBar.class.getResource("/Images/UltBar/Concert.png").toExternalForm(),
            Settings.HORIZONTAL_RESOLUTION, Settings.VERTICAL_RESOLUTION, true, true
    );
    private Image EdgeGradient = new Image(
            UltimateBar.class.getResource("/Images/UltBar/EdgeGradient.png").toExternalForm(),
            Settings.HORIZONTAL_RESOLUTION, Settings.VERTICAL_RESOLUTION, true, true
    );





    private int spriteIndex = 0;
    private int spriteCounter = 0;
    private int animationSpeed = 1;



    public UltimateBar() {
        Instance = this;

        for ( int i = 0 ; i < 60 ; i++){
            String number =  String.format("%02d", i);
            UltAnimation[i] = Utility.loadSprite("Images/UltAnimation/GlowStickAnimation_"+number+".png");
        }

    }

    public void update(double dt) {
        if (active) {
            elapsed += dt;
            energy = MAX_ENERGY * Math.max(0, 1 - elapsed / DURATION);
            if (elapsed >= DURATION) {
                resetUltBar();
                if (GameManager.instance.getGameState() == GameState.PLAYING) {
                    SoundManager.instance.playMusic("Sound/Music/BossTheme.wav");
                }
            }
            return;
        }

        energy = Math.min(MAX_ENERGY, energy + CHARGE_PER_SECOND * dt);
        if (KeyBoardInput.getInstance().isHeld(KeyCode.X)) {
            playULTIMATE();
        }
    }

    public void render(GraphicsContext gc) {
        barRender(gc);
        if (!active) return;
        gc.save();
        double ultelapse = Math.min(1.0, Math.min(elapsed * 0.5, DURATION - elapsed));
        double Offset = Utility.easeOutCubic(ultelapse);
        gc.drawImage(UltAnimation[spriteIndex], Settings.HORIZONTAL_RESOLUTION - (300 * Offset), 420, 300, 300);
        gc.drawImage(UltAnimation[spriteIndex], 300 * Offset, 420, -300, 300);
        gc.drawImage(UltDetail1,0,-710 + (Offset * 700) + Math.sin(GameManager.instance.getGameTime() * PI / 2) * 10,1280,720);
        spriteCounter++;

        if (spriteCounter >= animationSpeed) {
            spriteIndex++;


            if (spriteIndex >= UltAnimation.length) {
                spriteIndex = 0;
            }

            spriteCounter = 0; // Reset counter
        }
        gc.setGlobalBlendMode(BlendMode.OVERLAY);
        gc.setGlobalAlpha(.3 * ultelapse);
        Color overlayPaint = floor(elapsed) % 2 == 0 ? Color.color(0.859, 0.753, 0.467) : Color.color(0.596, 0.141, 0.831);
        gc.setFill(overlayPaint);
        gc.fillRect(0,0,1280,720);

        gc.setGlobalBlendMode(BlendMode.ADD);
        gc.setGlobalAlpha(ultelapse);
        gc.drawImage(EdgeGradient,0,0,1280,720);
        gc.restore();
    }

    public void playULTIMATE(){
        if (GameManager.instance.getGameState() != GameState.PLAYING || active || energy < MAX_ENERGY) {
            return;
        }
        active = true;
        SoundManager.instance.playMusic("Sound/Music/AmyTheme.wav");
        Boss.instance.getbossbulletPool().clearAll();
        GameManager.instance.getScreenShake().trigger(.25,30);
        SoundManager.instance.play(SoundId.BOSSCLEARSCREEN);
        CharacterScroller.INSTANCE.play(ScrollerType.AMY);
        //System.out.println("RUN");

    }

    public void resetUltBar(){
        energy = 0;
        elapsed = 0;
        active = false;
        Instance = this;
    }

    public boolean isInUltimate() {
        return active;
    }

    private void barRender(GraphicsContext gc){

        gc.save();
        gc.setImageSmoothing(true);
        double Posx = 920;
        double Posy = 200;
        gc.translate(Posx,Posy);
        gc.drawImage(UltBar,0,0,1400 * energy / MAX_ENERGY,256,0,0,350 * energy / MAX_ENERGY,63);
        gc.drawImage(UltBarBorder,0,0 , 350 , 63);
        gc.drawImage(UltBarDetail,0,0,350 , 63);

        if (energy == MAX_ENERGY){
            gc.drawImage(UltBarText,0,5 * sin(GameManager.instance.getGameTime() * Math.PI),350 , 63);
        }

        gc.restore();

    }
}
