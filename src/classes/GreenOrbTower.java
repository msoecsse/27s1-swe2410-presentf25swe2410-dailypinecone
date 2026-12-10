/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Classes.Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

package classes;

/**
 * Green Orb tower.
 */
public class GreenOrbTower extends Tower {
    private static final double ATTACK_RANGE = 500;
    private static final double ATTACK_COOLDOWN = 90;
    private static final double ATTACK_DAMAGE = 50;
    private static final double PROJECTILE_SPEED = 300;
    private static final String PROJECTILE_IMAGE = "file:src/images/greenorbprojectile.png";

    /**
     * Constructor.
     * @param x the x position of the tower
     * @param y the y position of the tower
     */
    public GreenOrbTower(double x, double y) {
        super(x, y,
                ATTACK_RANGE,
                ATTACK_COOLDOWN,
                ATTACK_DAMAGE,
                "file:src/images/greenorbturret.png");
    }

    @Override
    public void attack(Enemy target, ProjectilePool pool) {
        Projectile projectile = pool.acquire();
        if (projectile == null) {
            return; // pool exhausted
        }
        projectile.launch(getCenterX(), getCenterY(), target,
                ATTACK_DAMAGE, PROJECTILE_SPEED, PROJECTILE_IMAGE);
    }
}
