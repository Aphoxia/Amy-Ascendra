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
import java.util.stream.IntStream;

import static Utils.Utility.easeOutCubic;

public class Boss extends Entity{

    private final BulletPool bossbulletPool;

    public static Boss instance;

    private final List<BossState> states;

    private static final double MIN_RANDOM_MOVE_DISTANCE = 100;

    private boolean isAlive ;
    private int hp;
    private int maxHp;
    private int prevstateIndex = -1;
    private int prevprevstateIndex = -1;
    private BossState currentState;
    private final BossState phaseEnd;

    private final double AmpetudeSwing = 2;
    private final double AmpetudeSwingTime = 4;

    private Image ringImage = Utility.loadSprite("Images/Boss/Ring.png");
    private double ringRotation = 0;
    private double rotateSpeed = 180;

    private enum Phase {
        PHASE1(0), PHASE2(20_000), PHASE3(30_000), PHASE4(10_000), DEATH(40_000);

        private final int entryBonus;

        Phase(int entryBonus) {
            this.entryBonus = entryBonus;
        }
    }

    private Phase phase;

    private double startX, startY;
    private double targetX, targetY;
    private double moveDuration, moveElapsed;
    private boolean isMoving;
    private Interpolator moveEasing;

    private final Image[] sprites = new Image[4];
    private int spriteIndex = 0;
    private int spriteCounter = 0;
    private int animationSpeed = 15;

    private final BossState phaseEnter;
    private final BossState phaseDeath;
    private final BossState phaseLast;



    public Boss(double x, double y, double hitboxPercentage, double visualSize, BulletPool bossbulletPool) {
        super(x, y, visualSize, hitboxPercentage, bossbulletPool, true);
        instance = this;
        this.hitboxPercentage = hitboxPercentage;
        hp = Settings.BOSSHP;
        maxHp = Settings.BOSSHP;
        this.bossbulletPool = bossbulletPool;
        phaseEnter = new PHASEENTER(bossbulletPool);
        phaseEnd = new PHASEEND(bossbulletPool);
        phaseDeath = new PHASEDEATH(bossbulletPool);
        phaseLast = new PHASELAST(bossbulletPool);
        phase = Phase.PHASE1;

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

        currentState = phaseEnter;
        currentState.enter(this);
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

        Phase nextPhase = nextPhaseAtCurrentHealth();
        while (nextPhase != phase) {
            enterPhase(nextPhase);
            nextPhase = nextPhaseAtCurrentHealth();
        }
    }

    private Phase nextPhaseAtCurrentHealth() {
        double health = getHpPercent();
        return switch (phase) {
            case PHASE1 -> health < 0.70 ? Phase.PHASE2 : phase;
            case PHASE2 -> health < 0.35 ? Phase.PHASE3 : phase;
            case PHASE3 -> health < 0.05 ? Phase.PHASE4 : phase;
            case PHASE4 -> health <= 0 ? Phase.DEATH : phase;
            case DEATH -> phase;
        };
    }

    private void enterPhase(Phase nextPhase) {
        GameManager.instance.Score += nextPhase.entryBonus;
        currentState.exit(this);
        phase = nextPhase;
        bossbulletPool.clearAll();
        currentState = switch (phase) {
            case PHASE1 -> phaseEnter;
            case PHASE2, PHASE3 -> phaseEnd;
            case PHASE4 -> phaseLast;
            case DEATH -> phaseDeath;
        };
        currentState.enter(this);

        if (phase == Phase.DEATH) {
            SoundManager.instance.play(SoundId.BOSSCLEARSCREEN);
            SoundManager.instance.stopMusic();
            GameManager.instance.getScreenShake().trigger(.25, 18);
            GameManager.instance.StateChange(GameState.WIN);
            ParticleSystem.INSTANCE.flashCircle(x, y, 2, 512);
            double time = GameManager.instance.getGameTime();
            int timeBonus = Math.max(0, (int) (Settings.BonustimeScoreStart - time * (Settings.BonustimeScoreStart / 600.0)));
            GameManager.instance.Score += timeBonus;
            isAlive = false;
        }
    }

    private void advanceState() {
        if (phase == Phase.PHASE4) {
            return;
        }

        if (currentState != null) {
            currentState.exit(this);
        }



        IntStream phaseAttacks = switch (phase) {
            case PHASE1 -> IntStream.rangeClosed(0, 5);
            case PHASE2 -> IntStream.rangeClosed(6, 13);
            case PHASE3 -> IntStream.range(13, states.size());
            case PHASE4, DEATH -> throw new IllegalStateException("Boss cannot select an attack in " + phase);
        };
        int[] candidates = phaseAttacks
                .filter(index -> index != prevstateIndex && index != prevprevstateIndex)
                .toArray();
        int stateIndex = candidates[Utility.RandomInt(0, candidates.length - 1)];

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
        this.moveEasing = moveEasing;
        this.moveElapsed = 0;
        this.isMoving = true;

        if (duration <= 0) {
            x = targetX;
            y = targetY;
            this.isMoving = false;
        }
    }

    public void moveToRandom(double duration) {
        double left = Utility.shiftCordX(-200);
        double right = Utility.shiftCordX(200);
        double top = Utility.shiftCordY(300);
        double bottom = Utility.shiftCordY(50);

        for (int attempt = 0; attempt < 16; attempt++) {
            double destinationX = Utility.RandomDouble(left, right);
            double destinationY = Utility.RandomDouble(top, bottom);
            if (Math.hypot(destinationX - x, destinationY - y) >= MIN_RANDOM_MOVE_DISTANCE) {
                moveTo(destinationX, destinationY, duration, Interpolator.EASE_BOTH);
                return;
            }
        }

        // The farthest corner is always far enough, even if every random draw was too close.
        double destinationX = x < (left + right) / 2 ? right : left;
        double destinationY = y < (top + bottom) / 2 ? bottom : top;
        moveTo(destinationX, destinationY, duration, Interpolator.EASE_BOTH);
    }

    private void updateMovement(double dt) {
        if (!isMoving) return;
        moveElapsed = Math.min(moveElapsed + dt, moveDuration);
        double t = moveDuration <= 0.0  ? 1.0 : moveElapsed / moveDuration;
        double eased = easeOutCubic(t);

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
        prevstateIndex = -1;
        prevprevstateIndex = -1;
        currentState = phaseEnter;
        isAlive = false;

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
