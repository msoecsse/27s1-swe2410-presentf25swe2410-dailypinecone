/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */


/**
 * Rail gun tower.
 */
public class RailgunTower extends Tower {
    private static final double ATTACK_RANGE = 500;
    private static final double ATTACK_COOLDOWN = 180;
    private static final double ATTACK_DAMAGE = 100;
    private static final double PROJECTILE_SPEED = 600;
    private static final String PROJECTILE_IMAGE = "file:src/images/railgunprojectile.png";

    /**
     * Constructor.
     * @param x
     * @param y
     */
    public RailgunTower(double x, double y) {
        super(x, y,
                ATTACK_RANGE,
                ATTACK_COOLDOWN,
                ATTACK_DAMAGE,
                "file:src/images/railgunturret.png"
        );
    }

    /**
     * Tower Attack Function.
     * @param target
     * @param pool
     */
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
