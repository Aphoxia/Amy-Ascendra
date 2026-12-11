package BossStates;

import Entities.Boss;
import Entities.Player;
import Managers.SoundManager;
import PrefabPattern.BaseSpawner;
import PrefabPattern.BounceSpawner;
import PrefabPattern.BoundSpawner;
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

public class Phase3State3 implements BossState{

    private final double DURATION = 20;

    //SPAWNER SETTINGS
    private BaseSpawner EdgeSpawner1;
    private BaseSpawner EdgeSpawner2;
    private BaseSpawner EdgeSpawner3;
    private BaseSpawner EdgeSpawner4;
    private BaseSpawner EdgeSpawner5;
    private BaseSpawner EdgeSpawner6;
    private BaseSpawner EdgeSpawner7;
    private BaseSpawner EdgeSpawner8;

    private BaseSpawner StarSpawner1;
    private BaseSpawner StarSpawner2;
    private BaseSpawner StarSpawner3;
    private BaseSpawner StarSpawner4;


    private final List<BaseSpawner> spawners;
    private final List<TimedAction> actions;

    private double elapsed;
    private int nextAction;

    public Phase3State3(BulletPool pool) {

        initSpawner(pool);

        spawners = List.of(EdgeSpawner1, EdgeSpawner2, EdgeSpawner3, EdgeSpawner4
                , EdgeSpawner5, EdgeSpawner6, EdgeSpawner7,EdgeSpawner8,StarSpawner1,StarSpawner2,StarSpawner3,StarSpawner4);

        actions = List.of(
                new TimedAction(0.0, boss -> {
                    boss.moveTo(Utility.shiftCordX(0), Utility.shiftCordY(220), 1, Interpolator.EASE_BOTH);
                    EdgeSpawner1.StartObject();
                    EdgeSpawner2.StartObject();
                    EdgeSpawner3.StartObject();
                    EdgeSpawner4.StartObject();
                    EdgeSpawner5.StartObject();
                    EdgeSpawner6.StartObject();
                    EdgeSpawner7.StartObject();
                    EdgeSpawner8.StartObject();
                }),
                new TimedAction(2, boss -> {
                    EdgeSpawner1.StartSpawn();

                    EdgeSpawner3.StartSpawn();

                    EdgeSpawner5.StartSpawn();

                    EdgeSpawner7.StartSpawn();

                }),
                new TimedAction(3.5, boss -> {

                    StarSpawner1.StartObject();
                    StarSpawner2.StartObject();
                    SoundManager.instance.play(SoundId.SPAWNSFX1);

                    EdgeSpawner2.StartSpawn();

                    EdgeSpawner4.StartSpawn();

                    EdgeSpawner6.StartSpawn();

                    EdgeSpawner8.StartSpawn();
                }),
                new TimedAction(4.5, boss -> {

                    StarSpawner1.StartSpawn();
                    StarSpawner2.StartSpawn();
                    StarSpawner3.StartObject();
                    SoundManager.instance.play(SoundId.SPAWNSFX1);

                }),
                new TimedAction(5, boss -> {

                    StarSpawner3.StartSpawn();
                    StarSpawner4.StartObject();
                    SoundManager.instance.play(SoundId.SPAWNSFX1);

                }),
                new TimedAction(5.5, boss -> {

                    StarSpawner4.StartSpawn();
                    boss.moveToRandom(4);

                }),
                new TimedAction(10, boss -> {


                    boss.moveToRandom(6);

                }),
                new TimedAction(18, boss -> {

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
                0,300,300,0,10,10,false,false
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
                0,300,300,0,-10,10,false,false
        );

        BulletPattern pattern1 = new BulletPattern( 1,0);

        SpawnerConfig spawnerConfig1 = new SpawnerConfig(0 , 0 , 0 , .05, 40, 1);
        SpawnerConfig spawnerConfig2 = new SpawnerConfig(180 , 0 , 0 , .05, 40, 1);
        Image image = SpriteLoader.loadSprite("Images/Bullets/BulletSpriteSheet.png",32,32,13,0);

        EdgeSpawner1 = new BoundSpawner(Utility.shiftCordX(-270) ,0, 32 , .5 , pool,true ,image, 30, config1 , pattern1 , spawnerConfig1,0,50);
        EdgeSpawner2 = new BoundSpawner(Utility.shiftCordX(270) ,103, 32 , .5 , pool,false , image , 30, config2 , pattern1 , spawnerConfig2,0,100 / 2);
        EdgeSpawner3 = new BoundSpawner(Utility.shiftCordX(-270) ,103 * 2, 32 , .5 , pool,false , image , 30, config1 , pattern1 , spawnerConfig1,0,100/2);
        EdgeSpawner4 = new BoundSpawner(Utility.shiftCordX(270) ,103 * 3, 32 , .5 , pool,false , image , 30, config2 , pattern1 , spawnerConfig2,0,100 / 2);
        EdgeSpawner5 = new BoundSpawner(Utility.shiftCordX(-270) ,103 * 4, 32 , .5 , pool,false , image , 30, config1 , pattern1 , spawnerConfig1,0,100 / 2);
        EdgeSpawner6 = new BoundSpawner(Utility.shiftCordX(270) ,103 * 5, 32 , .5 , pool,false , image , 30, config2 , pattern1 , spawnerConfig2,0,100 / 2);
        EdgeSpawner7 = new BoundSpawner(Utility.shiftCordX(-270) ,103 * 6, 32 , .5 , pool,false , image , 30, config1 , pattern1 , spawnerConfig1,0,100 / 2);
        EdgeSpawner8 = new BoundSpawner(Utility.shiftCordX(270) ,103 * 7, 32 , .5 , pool,false , image , 30, config2 , pattern1 , spawnerConfig2,0,100 / 2);


        BulletConfig config3 = new BulletConfig(
                List.of( BulletType.ENEMY_Star4,
                        BulletType.ENEMY_Star5,
                        BulletType.ENEMY_BSTAR6,
                        BulletType.ENEMY_Star7,
                        BulletType.ENEMY_BSTAR8,
                        BulletType.ENEMY_BSTAR9,
                        BulletType.ENEMY_Star10,
                        BulletType.ENEMY_BSTAR11,
                        BulletType.ENEMY_Star12),
                360,200,200,0,30,5,false,false
        );

        BulletConfig config4 = new BulletConfig(
                List.of( BulletType.ENEMY_Bullet4,
                        BulletType.ENEMY_Bullet5,
                        BulletType.ENEMY_Bullet6,
                        BulletType.ENEMY_Bullet7,
                        BulletType.ENEMY_Bullet8,
                        BulletType.ENEMY_Bullet9,
                        BulletType.ENEMY_Bullet10,
                        BulletType.ENEMY_Bullet11,
                        BulletType.ENEMY_Bullet12),
                0,250,250,0,0,5,false,true);
        BulletPattern pattern2 = new BulletPattern( 6,360);
        SpawnerConfig spawnerConfig3 = new SpawnerConfig(0 , 0 , 0 , .25,3 , 4);
        StarSpawner1 = new BounceSpawner(Utility.shiftCordX(0),Utility.shiftCordY(220),64,.5,pool,true,image,240,config3,pattern2,spawnerConfig3,200);
        StarSpawner2 = new BounceSpawner(Utility.shiftCordX(0),Utility.shiftCordY(220),64,.5,pool,true,image,240,config3,pattern2,spawnerConfig3,200);
        SpawnerConfig spawnerConfig4 = new SpawnerConfig(0 , 0 , 0 , .1,6 , 4);
        StarSpawner3 = new BounceSpawner(Utility.shiftCordX(0),Utility.shiftCordY(220),32,.5,pool,true,image,500,config4,pattern1,spawnerConfig4,300);
        StarSpawner4 = new BounceSpawner(Utility.shiftCordX(0),Utility.shiftCordY(220),32,.5,pool,true,image,500,config4,pattern1,spawnerConfig4,300);


    }


}