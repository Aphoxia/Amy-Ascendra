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

    private final double MAXULTENERGY = 50;
    private double GAINULTRATE = Settings.PLAYERULTGAIN;
    private double currentEnergy;

    private final double UlTDURATION = 30;
    private double UlTtimer;
    private boolean InUltimate;
    private final double drainRate;

    //SPRITE
    private Image[] UltAnimation = new Image[60];
    private Image UltBar = Utility.loadSprite("Images/UltBar/UltimateBar.png");
    private Image UltBarBorder = Utility.loadSprite("Images/UltBar/UltimateBarBorder.png");
    private Image UltBarDetail = Utility.loadSprite("Images/UltBar/UltimateBarDetail.png");
    private Image UltBarText = Utility.loadSprite("Images/UltBar/UltimateBarText.png");
    private Image UltDetail1 = Utility.loadSprite("Images/UltBar/Concert.png");
    private Image EdgeGradient = Utility.loadSprite("Images/UltBar/EdgeGradient.png");





    private int spriteIndex = 0;
    private int spriteCounter = 0;
    private int animationSpeed = 1;



    public UltimateBar(){
        currentEnergy = 0;
        UlTtimer = 0;
        InUltimate =  false;
        Instance = this;
        drainRate = -MAXULTENERGY / UlTDURATION;

        for ( int i = 0 ; i < 60 ; i++){
            String number =  String.format("%02d", i);
            UltAnimation[i] = Utility.loadSprite("Images/UltAnimation/GlowStickAnimation_"+number+".png");
        }

    }

    public void update(double dt){
        double Rate  = InUltimate ? drainRate : GAINULTRATE;
        currentEnergy = min((currentEnergy +  (Rate * dt)) , MAXULTENERGY);

        if (!InUltimate && KeyBoardInput.getInstance().isHeld(KeyCode.X) && currentEnergy >= MAXULTENERGY){
            playULTIMATE();
        }

        if (InUltimate){
            UlTtimer += dt;



            }

            if (UlTtimer >= UlTDURATION || currentEnergy <= 0){
                UlTtimer = 0;
                if (GameManager.instance.getGameState() == GameState.PLAYING) {
                    SoundManager.instance.playMusic("Sound/Music/BossTheme.wav");
                }
                InUltimate = false;
            }
        }


    public void render(GraphicsContext gc) {
        barRender(gc);
        if (!InUltimate) return;
        gc.save();
        double ultelapse = Math.min(1.0, Math.min(UlTtimer * 0.5 , 30.0 - UlTtimer));
        double Offset = Utility.easeOutCubic(ultelapse);
        System.out.println(spriteIndex);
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
        Color overlayPaint = floor(UlTtimer) % 2 == 0 ? Color.color(0.859, 0.753, 0.467) : Color.color(0.596, 0.141, 0.831);
        gc.setFill(overlayPaint);
        gc.fillRect(0,0,1280,720);

        gc.setGlobalBlendMode(BlendMode.ADD);
        gc.setGlobalAlpha(ultelapse);
        gc.drawImage(EdgeGradient,0,0,1280,720);
        gc.restore();
    }

    public void playULTIMATE(){
        if (GameManager.instance.getGameState() != GameState.PLAYING) return;
        InUltimate = true;
        SoundManager.instance.playMusic("Sound/Music/AmyTheme.wav");
        Boss.instance.getbossbulletPool().clearAll();
        GameManager.instance.getScreenShake().trigger(.25,30);
        SoundManager.instance.play(SoundId.BOSSCLEARSCREEN);
        CharacterScroller.INSTANCE.play(ScrollerType.AMY);
        //System.out.println("RUN");

    }

    public void resetUltBar(){
        currentEnergy = 0;
        UlTtimer = 0;
        InUltimate =  false;
        Instance = this;
    }

    public boolean isInUltimate() {
        return InUltimate;
    }

    private void barRender(GraphicsContext gc){

        gc.save();
        gc.setImageSmoothing(true);
        double Posx = 920;
        double Posy = 200;
        gc.translate(Posx,Posy);
        gc.drawImage(UltBar,0,0,1400 * currentEnergy / MAXULTENERGY,256,0,0,350 * currentEnergy / MAXULTENERGY,63);
        gc.drawImage(UltBarBorder,0,0 , 350 , 63);
        gc.drawImage(UltBarDetail,0,0,350 , 63);

        if (currentEnergy == MAXULTENERGY){
            gc.drawImage(UltBarText,0,5 * sin(GameManager.instance.getGameTime() * Math.PI),350 , 63);
        }

        gc.restore();

    }
}
