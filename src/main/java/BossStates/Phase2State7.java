package BossStates;

import Entities.Boss;
import Entities.Player;
import Managers.SoundManager;
import PrefabPattern.*;
import ProjectiesLogic.*;
import Sound.SoundId;
import SpriteLoader.BulletType;
import SpriteLoader.SpriteLoader;
import UI.Border;
import Utils.TimedAction;
import Utils.Utility;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import System.CollisionSystem;


import java.util.List;

public class Phase2State7 implements BossState{

    private final double DURATION = 24;

    //SPAWNER SETTINGS

    private BaseSpawner SmallStar1;
    private BaseSpawner SmallStar2;
    private BaseSpawner BorderStar1;
    private BaseSpawner BorderStar2;
    private BaseSpawner BorderStar3;
    private BaseSpawner BorderStar4;
    private BaseSpawner RingSpawner1;

    private final List<BaseSpawner> spawners;
    private final List<TimedAction> actions;

    private double elapsed;
    private int nextAction;

    public Phase2State7(BulletPool pool) {

        initSpawner(pool);

        spawners = List.of(SmallStar1,SmallStar2,BorderStar1,BorderStar3,BorderStar2,BorderStar4,RingSpawner1);

        actions = List.of(
                new TimedAction(0.0, boss -> {
                    boss.moveToRandom(.5);
                    BorderStar1.StartObject();
                    BorderStar2.StartObject();
                    BorderStar3.StartObject();
                    BorderStar4.StartObject();
                    SoundManager.instance.play(SoundId.SPAWNSFX1);
                }),


                new TimedAction( 1 , boss -> {
                    boss.moveToRandom(7);
                }),
                new TimedAction( 3 , boss -> {
                    SmallStar1.StartSpawn();
                }),
                new TimedAction( 5 , boss -> {
                    BorderStar1.StartSpawn();
                    BorderStar2.StartSpawn();
                    BorderStar3.StartSpawn();
                    BorderStar4.StartSpawn();
                }),
                new TimedAction( 6 , boss -> {
                    RingSpawner1.StartSpawn();
                }),
                new TimedAction( 10 , boss -> {
                    boss.moveToRandom(7);
                }),
                new TimedAction( 12 , boss -> {
                    SmallStar2.StartSpawn();
                }),
                new TimedAction( 23 , boss -> {
                    DisableAllSpawner();
                })



        );
    }
    @Override
    public void enter(Boss boss) {
        elapsed = 0;
        nextAction = 0;
        System.out.println(elapsed);

        for (BaseSpawner spawner : spawners) {
            spawner.StopSpawn();
            if (spawner instanceof IResetMove iResetMove){
                iResetMove.ResetMove();
            }
        }
    }

    public void render(GraphicsContext gc){
        for (BaseSpawner spawner : spawners) {
            spawner.render(gc);
        }
    }

    @Override
    public boolean update(Boss boss, double dt) {

        RingSpawner1.setX(boss.getx());
        RingSpawner1.setY(boss.gety());

        elapsed += dt;

        while (nextAction < actions.size()
                && elapsed >= actions.get(nextAction).getTime()) {
            actions.get(nextAction++).run(boss);
        }

        for (BaseSpawner spawner : spawners) {
            spawner.update(dt);
            CollisionSystem.CheckPlayerHitObject(spawner , Player.getInstance());


        }

        return elapsed >= DURATION;
    }

    @Override
    public void exit(Boss boss) {
        for (BaseSpawner spawner : spawners) {
            spawner.StopObject();
        }
    }

    public void DisableAllSpawner(){
        for (BaseSpawner spawner : spawners) {
            spawner.StopObject();
        }
    }

    public void DAllSpawner(){
        for (BaseSpawner spawner : spawners) {
            spawner.StopSpawn();
        }
    }


    private void initSpawner(BulletPool pool){

        Image image = SpriteLoader.loadSprite("Images/Bullets/BulletSpriteSheet.png",32,32,13,0);


        BulletConfig config1 = new BulletConfig(
                List.of( BulletType.ENEMY_Bullet3,
                        BulletType.ENEMY_Bullet4,
                        BulletType.ENEMY_Bullet5,
                        BulletType.ENEMY_Bullet6),
                0,200,200,0,0,20,false,false
        );
        BulletPattern pattern1 = new BulletPattern( 2, 360);

        SpawnerConfig spawnerConfig1 = new SpawnerConfig(0 , 540 , 0 , 0, 1, .1);

        SmallStar1 = new SpeedSpawner(Utility.shiftCordX(0) ,Utility.shiftCordY(400), 64 , .5 , pool,false ,image , 100, config1 , pattern1, spawnerConfig1,0,75);
        SmallStar2 = new SpeedSpawner(Utility.shiftCordX(-400) ,Utility.shiftCordY(0), 64 , .5 , pool,false ,image , 100, config1 , pattern1, spawnerConfig1,75,0);

        BulletConfig config2 = new BulletConfig(
                List.of( BulletType.ENEMY_ORB3,
                        BulletType.ENEMY_ORB4,
                        BulletType.ENEMY_ORB5,
                        BulletType.ENEMY_ORB6,
                        BulletType.ENEMY_ORB7,
                        BulletType.ENEMY_ORB8,
                        BulletType.ENEMY_ORB9,
                        BulletType.ENEMY_ORB10),
                0,100,100,0,0,20,false,false
        );

        BulletPattern pattern2 = new BulletPattern( 8, 360);
        SpawnerConfig spawnerConfig2 = new SpawnerConfig(0 , 120 , 0 , .25, 5, 4);

        BorderStar1 = new BaseSpawner(Utility.shiftCordX(-270) ,Utility.shiftCordY(-360), 64 , .5 , pool,false ,image , 150, config2 , pattern2, spawnerConfig2);
        BorderStar2 = new BaseSpawner(Utility.shiftCordX(270) ,Utility.shiftCordY(360), 64 , .5 , pool,false ,image , 150, config2 , pattern2, spawnerConfig2);
        BorderStar3 = new BaseSpawner(Utility.shiftCordX(-270) ,Utility.shiftCordY(360), 64 , .5 , pool,false ,image , 150, config2 , pattern2, spawnerConfig2);
        BorderStar4 = new BaseSpawner(Utility.shiftCordX(270) ,Utility.shiftCordY(-360), 64 , .5 , pool,false ,image , 150, config2 , pattern2, spawnerConfig2);

        BulletConfig config3 = new BulletConfig(
                List.of( BulletType.ENEMY_Star3,
                        BulletType.ENEMY_Star4,
                        BulletType.ENEMY_Star10,
                        BulletType.ENEMY_Star11),
                200,300,300,0,0,20,false,false);
        BulletPattern pattern3 = new BulletPattern( 30, 360);
        SpawnerConfig spawnerConfig3 = new SpawnerConfig(0 , 0 , 0 , .25, 2, 5);

        RingSpawner1 = new BaseSpawner(Utility.shiftCordX(-270) ,Utility.shiftCordY(-360), 64 , .5 , pool,false ,null, 150, config3, pattern3, spawnerConfig3);

    }


}
