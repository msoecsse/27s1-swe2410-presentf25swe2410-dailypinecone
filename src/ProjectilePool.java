import java.util.ArrayList;
import java.util.List;

public class ProjectilePool {
    private List<Projectile> projectiles;
    private final int poolSize = 100;

    public ProjectilePool() {
        projectiles = new ArrayList<>();

        for (int i = 0; i < poolSize; i++) {
            projectiles.add(new Projectile());
        }
    }

    public Projectile acquire() {
        for (Projectile projectile : projectiles) {
            if (!projectile.isActive()) {
                projectile.activate();
                return projectile;
            }
        }
        return null;
    }

    public void release(Projectile projectile) {
        projectile.deactivate();
    }
}
