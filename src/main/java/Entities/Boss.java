package Entities;

import BossStates.*;
import Managers.GameManager;
import Managers.GameState;
import Managers.SoundManager;
import ProjectiesLogic.BulletPool;
import Sound.SoundId;
import Utils.Settings;
import Utils.Utility;
import javafx.animation.Interpolator;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import System.ParticleSystem;

import java.util.List;

import static java.lang.Math.max;

public class Boss extends Entity{

    private BulletPool bossbulletPool;

    public static Boss instance;

    private final List<BossState> states;

    private final double Phase2Threshold = 0.70;
    private final double Phase3Threshold = 0.35;
    private final double LASTATTACK3Threshold = 0.05;

    private boolean isAlive ;
    private int hp;
    private int maxHp;
    private int stateIndex = -1;
    private int prevstateIndex = -1;
    private int prevprevstateIndex = -1;
    private BossState currentState;
    private BossState PHASEEND;

    private final double AmpetudeSwing = 2;
    private final double AmpetudeSwingTime = 4;

    private Image ringImage = Utility.loadSprite("Images/Boss/Ring.png");
    private double ringRotation = 0;
    private double rotateSpeed = 180;

    private enum Phase{
        PHASE1,
        PHASE2,
        PHASE3,
        PHASE4,
        DEATH
    }

    private Phase phase;

    private double startX, startY;
    private double targetX, targetY;
    private double moveDuration, moveElapsed;
    private boolean isMoving;

    private final Image[] sprites = new Image[4];
    private int spriteIndex = 0;
    private int spriteCounter = 0;
    private int animationSpeed = 15;

    private BossState ENTER;
    private BossState PHASEDEATH;
    private BossState PHASELast;



    public Boss(double x , double y , double hitboxPercentage , double visualSize , BulletPool bossbulletPool){
        super(x,y,visualSize,hitboxPercentage,bossbulletPool,true);
        instance = this;
        this.hitboxPercentage = hitboxPercentage;
        hp = Settings.BOSSHP;
        maxHp = Settings.BOSSHP;
        this.bossbulletPool = bossbulletPool;
        phase = Phase.PHASE1;

        PHASELast = new PHASELAST(bossbulletPool);
        ENTER = new PHASEENTER(bossbulletPool);
        PHASEDEATH = new PHASEDEATH(bossbulletPool);
        PHASEEND = new PHASEEND(bulletPool);

        sprites[0] = Utility.loadSprite("Images/Boss/ConstellaAnit1.png");
        sprites[1] = Utility.loadSprite("Images/Boss/ConstellaAnit2.png");
        sprites[2] = Utility.loadSprite("Images/Boss/ConstellaAnit3.png");
        sprites[3] = Utility.loadSprite("Images/Boss/ConstellaAnit4.png");

        states = List.of(
                new Phase1State1(bossbulletPool),
                new Phase1State2(bossbulletPool),
                new Phase1State3(bossbulletPool),
                new Phase1State4(bossbulletPool),
                new Phase1State5(bossbulletPool),
                new Phase1State6(bossbulletPool),
                new Phase2State1(bossbulletPool),
                new Phase2State2(bossbulletPool),
                new Phase2State3(bossbulletPool),
                new Phase2State4(bossbulletPool),
                new Phase2State5(bossbulletPool),
                new Phase2State6(bossbulletPool),
                new Phase2State7(bossbulletPool),
                new Phase2_3Shared(bossbulletPool),
                new Phase3State1(bossbulletPool),
                new Phase3State2(bossbulletPool),
                new Phase3State3(bossbulletPool),
                new Phase3State4(bossbulletPool),
                new Phase3State5(bossbulletPool),
                new Phase3State6(bossbulletPool)
        );

        currentState = new PHASEENTER(bossbulletPool);
        //TESTING
    }

    public void render(GraphicsContext gc){
        if (phase == Phase.DEATH) return;

        renderRing(gc);
        gc.save();
        gc.setImageSmoothing(false);

        gc.drawImage(sprites[spriteIndex],x-96,y-96,192,192);
        spriteCounter++;

        if (spriteCounter >= animationSpeed) {
            spriteIndex++;

            // Loop back to the first image (0) after the 4th image (3)
            if (spriteIndex >= sprites.length) {
                spriteIndex = 0;
            }

            spriteCounter = 0; // Reset counter

        }
        currentState.render(gc);


        gc.restore();

    }

    private void renderRing(GraphicsContext gc){
        gc.save();

        gc.setImageSmoothing(true);
        gc.setGlobalAlpha(.75);
        gc.translate(x,y);
        gc.rotate(ringRotation);
        gc.drawImage(ringImage,-128 , -128,256,256);
        gc.restore();
    }

    public void update(double dt) {
        if (phase == Phase.DEATH) return;
        updateMovement(dt);
        ringRotation += (dt * rotateSpeed);

        if (currentState == null) {
            advanceState();
        }
        if(!isMoving) {
            y += (Math.sin(GameManager.instance.getGameTime() * 2)) * AmpetudeSwing / AmpetudeSwingTime ;
        }

        if (currentState.update(this, dt)) {
            advanceState();
        }

        if (getHpPercent() < Phase2Threshold && phase == Phase.PHASE1){
            GameManager.instance.Score += 20000;
            currentState.exit(this);
            phase = Phase.PHASE2;
            bossbulletPool.clearAll();
            currentState = PHASEEND;
            currentState.enter(this);
        }

        if (getHpPercent() < Phase3Threshold && phase == Phase.PHASE2){
            GameManager.instance.Score += 30000;
            currentState.exit(this);
            phase = Phase.PHASE3;
            bossbulletPool.clearAll();
            currentState = PHASEEND;
            currentState.enter(this);
        }

        if (getHpPercent() < LASTATTACK3Threshold && phase == Phase.PHASE3){
            GameManager.instance.Score += 10000;
            currentState.exit(this);
            phase = Phase.PHASE4;
            bossbulletPool.clearAll();
            currentState = PHASELast;
            currentState.enter(this);
        }

        if (getHpPercent() < 0 && phase == Phase.PHASE4){
            GameManager.instance.Score += 40000;
            currentState.exit(this);
            phase = Phase.DEATH;
            bossbulletPool.clearAll();
            currentState = PHASEDEATH;
            currentState.enter(this);
            SoundManager.instance.play(SoundId.BOSSCLEARSCREEN);
            SoundManager.instance.stopMusic();
            GameManager.getInstance().getScreenShake().trigger(.25 , 18);
            GameManager.instance.StateChange(GameState.WIN);
            ParticleSystem.INSTANCE.flashCircle(x,y,2,512);
            int BonusScore = max(0,(int) (Settings.BonustimeScoreStart - ( GameManager.instance.getGameTime() * ((double) Settings.BonustimeScoreStart / 600))));
            GameManager.instance.Score += BonusScore;
            isAlive = false;
        }

        //System.out.println(getHpPercent());

    }

    private void advanceState() {

        if(phase == Phase.PHASE4) return;

        if (currentState != null ) {
            currentState.exit(this);
        }



        while (stateIndex == prevstateIndex || stateIndex == prevprevstateIndex){
            switch (phase){
                case PHASE1 -> stateIndex = Utility.RandomInt(0,5);
                case PHASE2 -> stateIndex = Utility.RandomInt(6,13);
                case PHASE3 -> stateIndex = Utility.RandomInt(13,19);

            }


        }


        currentState = states.get(stateIndex);
        prevprevstateIndex = prevstateIndex;
        prevstateIndex = stateIndex;

        currentState.enter(this);


    }

    public void moveTo(double targetX, double targetY, double duration , Interpolator moveEasing) {

        this.targetX = targetX;
        this.targetY = targetY;
        this.startX = x;
        this.startY = y;
        this.moveDuration = duration;
        this.moveElapsed = 0;
        this.isMoving = true;

        if (duration <= 0) {
            x = targetX;
            y = targetY;
            this.isMoving = false;
        }
    }

    public void moveToRandom(double duration){

        double Xcord = Utility.RandomDouble(-200,200);
        double Ycord = Utility.RandomDouble(50,300);
        while (Utility.Distance(Xcord - x , Ycord - y) < 100){
            Xcord = Utility.RandomDouble(-200,200);
            Ycord = Utility.RandomDouble(50,300);
        }
        moveTo(Utility.shiftCordX(Utility.RandomDouble(-200,200)), Utility.shiftCordY(Utility.RandomDouble(50,300)), duration, Interpolator.EASE_BOTH);
    }

    private void updateMovement(double dt) {
        if (!isMoving) return;
        moveElapsed = Math.min(moveElapsed + dt, moveDuration);
        double t = moveDuration <= 0.0  ? 1.0 : moveElapsed / moveDuration;
        double eased = Utility.easeOutCubic(t);

        x = startX + (targetX - startX) * eased;
        y = startY + (targetY - startY) * eased;

        if (t >= 1) {
            x = targetX;
            y = targetY;
            isMoving = false;
        }  else{
            isMoving = true;
        }
    }

    public void resetBoss(){
        currentState.exit(this);
        setX(Utility.shiftCordX(0));
        setY(Utility.shiftCordY(800));

        isMoving = false;

        hp = Settings.BOSSHP;
        phase = Phase.PHASE1;
        bossbulletPool.clearAll();
        currentState = ENTER;
        isAlive = false;

        //currentState = new Phase3State6(bossbulletPool);
        //isAlive = true;

        currentState.enter(this);
    }

    public double getHpPercent(){
        if (maxHp == 0) return 1;
        return (double) hp / maxHp;
    }


    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getHp(){
        return hp;
    }

    public BulletPool getbossbulletPool(){
        return bossbulletPool;
    }

    public boolean isAlive(){
        return isAlive;
    }

    public void setAlive(boolean isAlive){
        this.isAlive = isAlive;
    }
}
