/**
 * Green Orb tower
 */
public class GreenOrbTower extends Tower {
    private static final double ATTACK_RANGE = 300;
    private static final double ATTACK_COOLDOWN = 90;
    private static final double ATTACK_DAMAGE = 200;
    private static final double PROJECTILE_SPEED = 150;
    private static final String PROJECTILE_IMAGE = "file:images/greenorbprojectile.png";

    /**
     * Constructor.
     * @param x
     * @param y
     */
    public GreenOrbTower(double x, double y) {
        super(x, y, ATTACK_RANGE, ATTACK_COOLDOWN, ATTACK_DAMAGE, "file:images/greenorbturret.png");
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
