/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Classes.Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

package classes;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.layout.Pane;

/**
 * Classes.ProjectilePool representing the ObjectPool that handles Classes.Projectile
 * acquisition and releasing.
 */
public class ProjectilePool {
    private final List<Projectile> projectiles;
    private final int poolSize = 100;

    /**
     * Creates an Classes.ProjectilePool object with a size of poolSize.
     * @param layer Pane for the projectiles to be added to
     */
    public ProjectilePool(Pane layer) {
        projectiles = new ArrayList<>();
        for (int i = 0; i < poolSize; i++) {
            Projectile projectile = new Projectile(this);
            projectiles.add(projectile);
            layer.getChildren().add(projectile.getView());
        }
    }

    /**
     * Updates all the Projectiles in the Classes.ProjectilePool.
     * @param dt change in time
     */
    public void update(double dt) {
        for (Projectile projectile : projectiles) {
            projectile.update(dt);
        }
    }

    /**
     * Returns an inactive projectile (marking it as active after) or null if none are available.
     * @return inactive projectile, or null if none are available
     */
    public Projectile acquire() {
        for (Projectile projectile : projectiles) {
            if (!projectile.isActive()) {
                projectile.activate();
                return projectile;
            }
        }
        return null;
    }

    /**
     * Releases/deactivates the given projectile so it can be reused.
     * @param projectile the projectile that's being released
     */
    public void release(Projectile projectile) {
        // DeMorgan's Law for swapping if statement logic goes crazy
        if (projectile != null && projectile.isActive()) {
            projectile.deactivate();
        }
    }

    /**
     * Returns the active number of Projectiles in the Classes.ProjectilePool.
     * @return the active number of Projectiles in the Classes.ProjectilePool
     */
    public int getActiveCount() {
        int count = 0;
        for (Projectile projectile : projectiles) {
            if (projectile.isActive()) {
                count++;
            }
        }
        return count;
    }

    public int getCapacity() {
        return poolSize;
    }
}
