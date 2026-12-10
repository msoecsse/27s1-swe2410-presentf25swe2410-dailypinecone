/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Classes.Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

package classes;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.HashMap;
import java.util.Map;

/**
 * Classes.Projectile class that handles launching itself, resetting itself, and updating itself.
 */
public class Projectile {
    private static final double SIZE = 80;
    private static final Map<String, Image> IMAGE_CACHE = new HashMap<>();

    private double x;
    private double y;
    private double damage;
    private double speed;
    private boolean active;
    private Enemy target;
    private final ProjectilePool pool;
    private final ImageView view = new ImageView();

    /**
     * Constructor for a Classes.Projectile that assigned it to the Classes.ProjectilePool.
     * @param pool the Classes.ProjectilePool the Classes.Projectile belongs to
     */
    public Projectile(ProjectilePool pool) {
        this.pool = pool;
        view.setFitWidth(SIZE);
        view.setPreserveRatio(true);
        view.setMouseTransparent(true);
        reset();
    }

    /**
     * Initializes and activates this projectile.
     * @param x starting x position
     * @param y starting y position
     * @param target the target enemy
     * @param damage the damage for the projectile
     * @param speed the speed of the projectile
     * @param imagePath the path to the projectile sprite
     */
    public void launch(double x, double y, Enemy target,
                       double damage, double speed, String imagePath) {
        this.x = x;
        this.y = y;
        this.target = target;
        this.damage = damage;
        this.speed = speed;
        view.setImage(IMAGE_CACHE.computeIfAbsent(imagePath, Image::new));
        view.setVisible(true);
        syncView();
        activate();
    }

    /**
     * Called once per frame in game loop to update the projectile.
     * @param dt change in time
     */
    public void update(double dt) {
        if (!active) {
            return;
        }

        // If nothing left to hit, target died or already left the map
        if (target == null || !target.isAlive() || target.hasReachedEnd()) {
            pool.release(this);
            return;
        }

        // Updating distances
        double dx = target.getX() - x;
        double dy = target.getY() - y;
        double distance = Math.sqrt(dx * dx + dy * dy);
        double step = speed * dt;

        // Classes.Projectile hitting during this frame (prevents overshooting for large dt)
        if (distance <= step) {
            target.takeDamage(damage);
            pool.release(this);
            return;
        }

        // Updating position
        x += (dx / distance) * step;
        y += (dy / distance) * step;

        view.setRotate(Math.toDegrees(Math.atan2(dy, dx))); // since sprite points right
        syncView();
    }

    /**
     * Sets the Classes.Projectile as active.
     */
    public void activate() {
        active = true;
    }

    /**
     * Deactivates and resets every property of the projectile so nothing carries over.
     */
    public void deactivate() {
        reset();
    }

    private void reset() {
        x = 0;
        y = 0;
        damage = 0;
        speed = 0;
        target = null;
        active = false;
        view.setVisible(false);
    }

    private void syncView() {
        view.setLayoutX(x - view.getBoundsInLocal().getWidth() / 2);
        view.setLayoutY(y - view.getBoundsInLocal().getHeight() / 2);
    }

    public boolean isActive() {
        return active;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public double getDamage() {
        return damage;
    }
    public double getSpeed() {
        return speed;
    }
    public ImageView getView() {
        return view;
    }
    public void setX(double x) {
        this.x = x;
    }
    public void setY(double y) {
        this.y = y;
    }
    public void setDamage(double damage) {
        this.damage = damage;
    }
    public void setSpeed(double speed) {
        this.speed = speed;
    }
}
