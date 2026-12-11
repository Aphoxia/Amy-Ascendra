package BossStates;

import Entities.Boss;
import Entities.Player;
import Managers.SoundManager;
import PrefabPattern.BaseSpawner;
import ProjectiesLogic.*;
import Sound.SoundId;
import SpriteLoader.BulletType;
import SpriteLoader.SpriteLoader;
import Utils.TimedAction;
import Utils.Utility;
import javafx.animation.Interpolator;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import System.CollisionSystem;


import java.util.List;

public class Phase3State4 implements BossState{

    private final double DURATION = 15;

    //SPAWNER SETTINGS
    private BaseSpawner RingSpawner1;
    private BaseSpawner RingSpawner2;
    private BaseSpawner RingSpawner3;
    private BaseSpawner RingSpawner4;
    private BaseSpawner RingSpawner5;

    private BaseSpawner RingSpawner6;
    private BaseSpawner RingSpawner7;
    private BaseSpawner RingSpawner8;



    private final List<BaseSpawner> spawners;
    private final List<TimedAction> actions;

    private double elapsed;
    private int nextAction;

    public Phase3State4(BulletPool pool) {

        initSpawner(pool);

        spawners = List.of(RingSpawner1,RingSpawner2,RingSpawner3,RingSpawner4,RingSpawner5
        ,RingSpawner6,RingSpawner7,RingSpawner8);

        actions = List.of(
                new TimedAction(0.0, boss -> {
                    boss.moveTo(Utility.shiftCordX(0), Utility.shiftCordY(220), 1, Interpolator.EASE_BOTH);
                    RingSpawner1.StartObject();
                    RingSpawner2.StartObject();
                    RingSpawner3.StartObject();
                    RingSpawner4.StartObject();
                    SoundManager.instance.play(SoundId.SPAWNSFX1);

                }),
                new TimedAction(2, boss -> {
                    RingSpawner1.StartSpawn();
                    RingSpawner2.StartSpawn();
                    RingSpawner3.StartSpawn();
                    RingSpawner4.StartSpawn();
                    boss.moveToRandom(4);

                }),new TimedAction(2, boss -> {
                    RingSpawner1.StartSpawn();
                    RingSpawner2.StartSpawn();
                    RingSpawner3.StartSpawn();
                    RingSpawner4.StartSpawn();
                    boss.moveToRandom(4);
                }),
                new TimedAction(3, boss -> {

                    RingSpawner5.StartSpawn();

                }),
                new TimedAction(13, boss -> {

                    RingSpawner6.StartSpawn();
                    RingSpawner7.StartSpawn();
                    RingSpawner8.StartSpawn();

                }),
                new TimedAction(14, boss -> {

                    DisableAllSpawner();

                })


        );
    }

    public void DisableAllSpawner(){
        for (BaseSpawner spawner : spawners) {
            spawner.StopObject();
        }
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

        double offset = 64;
        RingSpawner1.setX(boss.getx() - offset);
        RingSpawner1.setY(boss.gety() - offset);
        RingSpawner2.setX(boss.getx() - offset);
        RingSpawner2.setY(boss.gety() + offset);
        RingSpawner3.setX(boss.getx() + offset);
        RingSpawner3.setY(boss.gety() - offset);
        RingSpawner4.setX(boss.getx() + offset);
        RingSpawner4.setY(boss.gety() + offset);
        RingSpawner5.setX(boss.getx());
        RingSpawner5.setY(boss.gety());
        RingSpawner6.setX(boss.getx());
        RingSpawner6.setY(boss.gety());
        RingSpawner7.setX(boss.getx());
        RingSpawner7.setY(boss.gety());
        RingSpawner8.setX(boss.getx());
        RingSpawner8.setY(boss.gety());


        elapsed += dt;

        while (nextAction < actions.size()
                && elapsed >= actions.get(nextAction).getTime()) {
            actions.get(nextAction++).run(boss);
        }


        for (BaseSpawner spawner : spawners) {
            spawner.update(dt);
            CollisionSystem.CheckPlayerHitObject(spawner, Player.getInstance());
        }
        return elapsed >= DURATION;

    }

    @Override
    public void exit(Boss boss) {
        for (BaseSpawner spawner : spawners) {
            spawner.StopObject();
        }
    }

    @Override
    public void render(GraphicsContext gc) {
        for (BaseSpawner spawner : spawners) {
            spawner.render(gc);
        }
    }

    private void initSpawner(BulletPool pool){


        Image image = SpriteLoader.loadSprite("Images/Bullets/BulletSpriteSheet.png",32,32,13,0);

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
                0,150,150,50,20,10,false,false
        );

        BulletConfig config2 = new BulletConfig(
                List.of( BulletType.ENEMY_Bullet4,
                        BulletType.ENEMY_Bullet5,
                        BulletType.ENEMY_Bullet6,
                        BulletType.ENEMY_Bullet7,
                        BulletType.ENEMY_Bullet8,
                        BulletType.ENEMY_Bullet9,
                        BulletType.ENEMY_Bullet10,
                        BulletType.ENEMY_Bullet11,
                        BulletType.ENEMY_Bullet12),
                0,150,150,50,-20,10,false,false
        );


        BulletPattern pattern1 = new BulletPattern( 2,360);

        SpawnerConfig spawnerConfig1 = new SpawnerConfig(90 , 240 , 0 , 0, 1, .04);
        SpawnerConfig spawnerConfig2 = new SpawnerConfig(90 , -240 , 0 , 0, 1, .04);

        RingSpawner1 = new BaseSpawner(Utility.shiftCordX(0),Utility.shiftCordY(0),32,.5,pool,false,image,500,config1,pattern1,spawnerConfig1);
        RingSpawner2 = new BaseSpawner(Utility.shiftCordX(0),Utility.shiftCordY(0),32,.5,pool,false,image,500,config1,pattern1,spawnerConfig1);
        RingSpawner3 = new BaseSpawner(Utility.shiftCordX(0),Utility.shiftCordY(0),32,.5,pool,false,image,500,config2,pattern1,spawnerConfig2);
        RingSpawner4 = new BaseSpawner(Utility.shiftCordX(0),Utility.shiftCordY(0),32,.5,pool,false,image,500,config2,pattern1,spawnerConfig2);

        BulletConfig config3 = new BulletConfig(
                List.of( BulletType.ENEMY_BSTAR4,
                        BulletType.ENEMY_BSTAR5,
                        BulletType.ENEMY_BSTAR6,
                        BulletType.ENEMY_BSTAR7,
                        BulletType.ENEMY_BSTAR8,
                        BulletType.ENEMY_BSTAR9,
                        BulletType.ENEMY_BSTAR10,
                        BulletType.ENEMY_BSTAR11,
                        BulletType.ENEMY_BSTAR12),
                300,200,200,50,20,10,false,false
        );
        BulletPattern pattern2 = new BulletPattern( 20,360);
        SpawnerConfig spawnerConfig3 = new SpawnerConfig(0 , 50 , 0 , .1, 2, 5);

        RingSpawner5 = new BaseSpawner(Utility.shiftCordX(0),Utility.shiftCordY(0),32,.5,pool,false,null,500,config3,pattern2,spawnerConfig3);

        BulletConfig config4 = new BulletConfig(
                List.of( BulletType.ENEMY_BSTAR4,
                        BulletType.ENEMY_BSTAR5,
                        BulletType.ENEMY_BSTAR6),

                200,100,100,0,0,10,false,false
        );
        BulletConfig config5 = new BulletConfig(
                List.of( BulletType.ENEMY_BSTAR4,
                        BulletType.ENEMY_BSTAR5,
                        BulletType.ENEMY_BSTAR6),

                250,200,200,0,0,10,false,false
        );
        BulletConfig config6 = new BulletConfig(
                List.of( BulletType.ENEMY_BSTAR4,
                        BulletType.ENEMY_BSTAR5,
                        BulletType.ENEMY_BSTAR6),

                300,300,300,0,0,10,false,false
        );
        SpawnerConfig spawnerConfig4 = new SpawnerConfig(0 , 50 , 0 , .1, 1, 5);

        RingSpawner6 = new BaseSpawner(Utility.shiftCordX(0),Utility.shiftCordY(0),32,.5,pool,false,null,500,config4,pattern2,spawnerConfig4);
        RingSpawner7 = new BaseSpawner(Utility.shiftCordX(0),Utility.shiftCordY(0),32,.5,pool,false,null,500,config5,pattern2,spawnerConfig4);
        RingSpawner8 = new BaseSpawner(Utility.shiftCordX(0),Utility.shiftCordY(0),32,.5,pool,false,null,500,config6,pattern2,spawnerConfig4);
    }


}