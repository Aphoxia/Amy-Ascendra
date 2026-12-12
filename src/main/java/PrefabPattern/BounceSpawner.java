package PrefabPattern;

import Managers.SoundManager;
import ProjectiesLogic.BulletConfig;
import ProjectiesLogic.BulletPattern;
import ProjectiesLogic.BulletPool;
import ProjectiesLogic.SpawnerConfig;
import Sound.SoundId;
import Utils.Settings;
import Utils.Utility;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class BounceSpawner extends BaseSpawner implements IResetMove {

    private double vx;
    private double vy;

    private double Startx;
    private double Starty;

    private double Startvy;
    private double Startvx;

    public BounceSpawner(
            double x,
            double y,
            double visualSize,
            double hitboxPercentage,
            BulletPool bulletPool,
            boolean canHit,
            Image sprite,
            double visualSpinSpeed,
            BulletConfig bulletConfig,
            BulletPattern bulletPattern,
            SpawnerConfig spawnerConfig,
            double vx,
            double vy)
    {
        super(x, y, visualSize, hitboxPercentage, bulletPool, canHit, sprite, visualSpinSpeed, bulletConfig, bulletPattern, spawnerConfig);
        this.vx = vx;
        this.vy = vy;

        this.Startx = x;
        this.Starty = y;

        this.Startvy = vy;
        this.Startvx = vx;
    }

    public BounceSpawner(
            double x,
            double y,
            double visualSize,
            double hitboxPercentage,
            BulletPool bulletPool,
            boolean canHit,
            Image sprite,
            double visualSpinSpeed,
            BulletConfig bulletConfig,
            BulletPattern bulletPattern,
            SpawnerConfig spawnerConfig,
            double Speed)
    {
        super(x, y, visualSize, hitboxPercentage, bulletPool, canHit, sprite, visualSpinSpeed, bulletConfig, bulletPattern, spawnerConfig);
        double degree = Math.toRadians(Utility.RandomInt(0,360));
        this.vx = Speed * Math.cos(degree);
        this.vy = Speed * Math.sin(degree);

        this.Startx = x;
        this.Starty = y;

        this.Startvy = vy;
        this.Startvx = vx;
    }

    public void update(double dt) {
        if (!active) return;
        super.update(dt);
        moveLogic(dt);
    }

    public void render(GraphicsContext gc){
        super.render(gc);
    }

    private void moveLogic(double dt) {
        x += vx * dt;
        y += vy * dt;

        double left = (Settings.HORIZONTAL_RESOLUTION - Settings.PlayAreaX) / 2.0;
        double right = left + Settings.PlayAreaX;
        boolean bouncedX = (x < left && vx < 0) || (x > right && vx > 0);
        boolean bouncedY = (y < 0 && vy < 0) || (y > Settings.PlayAreaY && vy > 0);

        x = Math.clamp(x, left, right);
        y = Math.clamp(y, 0, Settings.PlayAreaY);
        if (bouncedX) {
            vx = -vx;
        }
        if (bouncedY) {
            vy = -vy;
        }
        if (bouncedX || bouncedY) {
            SoundManager.instance.play(SoundId.SPAWNSFX1);
        }

        bulletSpawner.setX(x);
        bulletSpawner.setY(y);
    }

    public void ResetMove(){
        x = Startx;
        y = Starty;

        vy = Startvy;
        vx = Startvx;

        bulletSpawner.setX(x);
        bulletSpawner.setY(y);
    }


}
