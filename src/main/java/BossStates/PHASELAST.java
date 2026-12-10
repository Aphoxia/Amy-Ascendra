package BossStates;

import Entities.Boss;
import Managers.GameManager;
import Managers.SoundManager;
import PrefabPattern.BaseSpawner;
import ProjectiesLogic.*;
import Sound.SoundId;
import SpriteLoader.BulletType;
import SpriteLoader.SpriteLoader;
import UI.CharacterScroller;
import UI.ScrollerType;
import Utils.TimedAction;
import Utils.Utility;
import javafx.animation.Interpolator;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;


import java.util.List;

public class PHASELAST implements BossState{

    private final double DURATION = Integer.MAX_VALUE;

    //SPAWNER SETTINGS
    private BaseSpawner bulletspawner1;

    private BaseSpawner StarSpawner1;
    private BaseSpawner StarSpawner2;
    private BaseSpawner StarSpawner3;
    private BaseSpawner StarSpawner4;
    private BaseSpawner StarSpawner5;
    private BaseSpawner StarSpawner6;
    private BaseSpawner StarSpawner7;
    private BaseSpawner StarSpawner8;
    private BaseSpawner StarSpawner9;
    private BaseSpawner StarSpawner10;

    private final List<BaseSpawner> spawners;
    private final List<TimedAction> actions;

    private double elapsed;
    private int nextAction;

    public PHASELAST(BulletPool pool) {

        initSpawner(pool);
        spawners = List.of(bulletspawner1,StarSpawner1,StarSpawner2,StarSpawner3,
                StarSpawner4,StarSpawner5,StarSpawner6,StarSpawner7,StarSpawner8,StarSpawner9,StarSpawner10);

        actions = List.of(
                new TimedAction(0.0, boss -> {
                    boss.moveTo(Utility.shiftCordX(0), Utility.shiftCordY(250), 1, Interpolator.EASE_BOTH);
                    boss.getbossbulletPool().clearAll();
                    GameManager.getInstance().getScreenShake().trigger(.25 , 18);
                    SoundManager.instance.play(SoundId.BOSSCLEARSCREEN);
                    CharacterScroller.INSTANCE.play(ScrollerType.CONSTELLA);
                }),
                new TimedAction( 1 , boss -> {
                    StarSpawner1.StartObject();
                    StarSpawner2.StartObject();
                    StarSpawner3.StartObject();
                    StarSpawner4.StartObject();
                    StarSpawner5.StartObject();
                    StarSpawner6.StartObject();
                    StarSpawner7.StartObject();
                    StarSpawner8.StartObject();
                    StarSpawner9.StartObject();
                    StarSpawner10.StartObject();
                    bulletspawner1.StartSpawn();
                }),
                new TimedAction( 2 , boss -> {
                    StarSpawner1.StartSpawn();
                    StarSpawner2.StartSpawn();
                    StarSpawner3.StartSpawn();
                    StarSpawner4.StartSpawn();
                    StarSpawner5.StartSpawn();
                }),

                new TimedAction( 7 , boss -> {
                    StarSpawner6.StartSpawn();
                    StarSpawner7.StartSpawn();
                    StarSpawner8.StartSpawn();
                    StarSpawner9.StartSpawn();
                    StarSpawner10.StartSpawn();
                })



        );

    }
    @Override
    public void enter(Boss boss) {
        elapsed = 0;
        nextAction = 0;

        for (BaseSpawner spawner : spawners) {
            spawner.StopSpawn(); // Reset its firing timer/counters.
        }
    }

    @Override
    public boolean update(Boss boss, double dt) {


        elapsed += dt;

        while (nextAction < actions.size()
                && elapsed >= actions.get(nextAction).getTime()) {
            actions.get(nextAction++).run(boss);
        }

        for (BaseSpawner spawner : spawners) {
            spawner.update(dt);
        }

        return false;
    }

    @Override
    public void exit(Boss boss) {
        for (BaseSpawner spawner : spawners) {
            spawner.StopSpawn();
        }
    }

    @Override
    public void render(GraphicsContext gc) {
        for (BaseSpawner spawner : spawners) {
            spawner.render(gc);
        }
    }

    private void initSpawner(BulletPool pool){
        BulletConfig config2 = new BulletConfig(
                List.of( BulletType.ENEMY_BSTAR4,
                        BulletType.ENEMY_BSTAR5,
                        BulletType.ENEMY_BSTAR6,
                        BulletType.ENEMY_BSTAR7,
                        BulletType.ENEMY_BSTAR8,
                        BulletType.ENEMY_BSTAR9,
                        BulletType.ENEMY_BSTAR10,
                        BulletType.ENEMY_BSTAR11,
                        BulletType.ENEMY_BSTAR12),
                360,200,200,0,0,10,false,false
        );
        BulletConfig config1 = new BulletConfig(
                List.of( BulletType.ENEMY_Bullet4,
                        BulletType.ENEMY_Bullet5,
                        BulletType.ENEMY_Bullet6,
                        BulletType.ENEMY_Bullet7,
                        BulletType.ENEMY_Bullet8,
                        BulletType.ENEMY_Bullet9,
                        BulletType.ENEMY_Bullet10,
                        BulletType.ENEMY_Bullet11,
                        BulletType.ENEMY_Bullet12),
                0,100,100,0,0,10,false,false
        );


        Image image = SpriteLoader.loadSprite("Images/Bullets/BulletSpriteSheet.png",32,32,13,0);

        BulletPattern pattern1 = new BulletPattern( 2, 360);
        BulletPattern pattern2 = new BulletPattern( 6, 360);
        SpawnerConfig spawnerConfig1 = new SpawnerConfig(0 , 250 , 0 , .05, 100, 5);
        SpawnerConfig spawnerConfig2 = new SpawnerConfig(0 , 120 , 0 , .25, 20, 5);
        StarSpawner1 = new BaseSpawner(Utility.shiftCordX(0) ,Utility.shiftCordY(100), 60 , .5 , pool,true , image , 250, config1 , pattern1 , spawnerConfig1);
        StarSpawner2 = new BaseSpawner(Utility.shiftCordX(-100) ,Utility.shiftCordY(200), 60 , .5 , pool,true , image , 250, config1 , pattern1 , spawnerConfig1);
        StarSpawner3 = new BaseSpawner(Utility.shiftCordX(100) ,Utility.shiftCordY(200), 60 , .5 , pool,true , image , 250, config1 , pattern1 , spawnerConfig1);
        StarSpawner4 = new BaseSpawner(Utility.shiftCordX(-150) ,Utility.shiftCordY(325), 60 , .5 , pool,true , image , 250, config1 , pattern1 , spawnerConfig1);
        StarSpawner5 = new BaseSpawner(Utility.shiftCordX(150) ,Utility.shiftCordY(325), 60 , .5 , pool,true , image , 250, config1 , pattern1 , spawnerConfig1);
        StarSpawner6 = new BaseSpawner(Utility.shiftCordX(0) ,Utility.shiftCordY(100), 60 , .5 , pool,true , image , 250, config2 , pattern2 , spawnerConfig2);
        StarSpawner7 = new BaseSpawner(Utility.shiftCordX(-100) ,Utility.shiftCordY(200), 60 , .5 , pool,true , image , 250, config2 , pattern2 , spawnerConfig2);
        StarSpawner8 = new BaseSpawner(Utility.shiftCordX(100) ,Utility.shiftCordY(200), 60 , .5 , pool,true , image , 250, config2 , pattern2, spawnerConfig2);
        StarSpawner9 = new BaseSpawner(Utility.shiftCordX(-150) ,Utility.shiftCordY(325), 60 , .5 , pool,true , image , 250, config2 , pattern2 , spawnerConfig2);
        StarSpawner10 = new BaseSpawner(Utility.shiftCordX(150) ,Utility.shiftCordY(325), 60 , .5 , pool,true , image , 250, config2 , pattern2 , spawnerConfig2);

        BulletConfig config3 = new BulletConfig(
                List.of( BulletType.ENEMY_Bullet5,
                        BulletType.ENEMY_Bullet6,
                        BulletType.ENEMY_Bullet3,
                        BulletType.ENEMY_Bullet4,
                        BulletType.ENEMY_Bullet9,
                        BulletType.ENEMY_Bullet10
                ),
                0,350,350,-100,0,15,false,true
        );

        BulletPattern pattern3 = new BulletPattern( 1, 0);
        SpawnerConfig spawnerConfig4 = new SpawnerConfig(0 , 75 , 0 , .1, 5, 2);

        bulletspawner1 = new BaseSpawner(Utility.shiftCordX(0) ,Utility.shiftCordY(250), 60 , .5 , pool,false , null , 0, config3 , pattern3, spawnerConfig4);
    }


}