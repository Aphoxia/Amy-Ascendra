package BossStates;

import Entities.Boss;
import Entities.Player;
import Managers.SoundManager;
import PrefabPattern.BaseSpawner;
import PrefabPattern.SpeedSpawner;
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

public class Phase3State5 implements BossState{

    private final double DURATION = 6;

    //SPAWNER SETTINGS
    private BaseSpawner EdgeSpawner1;
    private BaseSpawner EdgeSpawner2;
    private BaseSpawner EdgeSpawner3;
    private BaseSpawner EdgeSpawner4;

    private BaseSpawner EdgeSpawner5;
    private BaseSpawner EdgeSpawner6;
    private BaseSpawner EdgeSpawner7;
    private BaseSpawner EdgeSpawner8;





    private final List<BaseSpawner> spawners;
    private final List<TimedAction> actions;

    private double elapsed;
    private int nextAction;

    public Phase3State5(BulletPool pool) {

        initSpawner(pool);

        spawners = List.of(EdgeSpawner1,EdgeSpawner2,EdgeSpawner3,EdgeSpawner4,EdgeSpawner5,EdgeSpawner6,EdgeSpawner7,EdgeSpawner8);

        actions = List.of(
                new TimedAction(0.0, boss -> {
                    boss.moveToRandom(2);
                }),
                new TimedAction(.5, boss -> {
                    EdgeSpawner1.StartSpawn();
                    EdgeSpawner3.StartSpawn();


                }),new TimedAction(1.5, boss -> {
                    EdgeSpawner2.StartSpawn();
                    EdgeSpawner4.StartSpawn();
                })
                ,new TimedAction(2, boss -> {
                    EdgeSpawner5.StartSpawn();
                    EdgeSpawner7.StartSpawn();
                })
                ,new TimedAction(2.5, boss -> {
                    EdgeSpawner6.StartSpawn();
                    EdgeSpawner8.StartSpawn();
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
                0,200,200,0,0,10,false,false
        );


        BulletPattern pattern1 = new BulletPattern( 2,360);

        SpawnerConfig spawnerConfig1 = new SpawnerConfig(90 , 0 , 0 , 0, 1, .2);

        EdgeSpawner1 = new SpeedSpawner(Utility.shiftCordX(-270),Utility.shiftCordY(Utility.RandomInt(-340,0)),32,.5,pool,true,image,250,config1,pattern1,spawnerConfig1,200,0);
        EdgeSpawner2 = new SpeedSpawner(Utility.shiftCordX(-270),Utility.shiftCordY(Utility.RandomInt(0,340)),32,.5,pool,true,image,250,config1,pattern1,spawnerConfig1,200,0);
        EdgeSpawner5 = new SpeedSpawner(Utility.shiftCordX(-270),Utility.shiftCordY(Utility.RandomInt(-340,0)),32,.5,pool,true,image,250,config1,pattern1,spawnerConfig1,200,0);
        EdgeSpawner6 = new SpeedSpawner(Utility.shiftCordX(-270),Utility.shiftCordY(Utility.RandomInt(0,340)),32,.5,pool,true,image,250,config1,pattern1,spawnerConfig1,200,0);
        EdgeSpawner3 = new SpeedSpawner(Utility.shiftCordX(270),Utility.shiftCordY(Utility.RandomInt(-340,0)),32,.5,pool,true,image,250,config1,pattern1,spawnerConfig1,-200,0);
        EdgeSpawner4 = new SpeedSpawner(Utility.shiftCordX(270),Utility.shiftCordY(Utility.RandomInt(0,340)),32,.5,pool,true,image,250,config1,pattern1,spawnerConfig1,-200,0);
        EdgeSpawner7 = new SpeedSpawner(Utility.shiftCordX(270),Utility.shiftCordY(Utility.RandomInt(-340,0)),32,.5,pool,true,image,250,config1,pattern1,spawnerConfig1,-200,0);
        EdgeSpawner8 = new SpeedSpawner(Utility.shiftCordX(270),Utility.shiftCordY(Utility.RandomInt(0,340)),32,.5,pool,true,image,250,config1,pattern1,spawnerConfig1,-200,0);
    }


}