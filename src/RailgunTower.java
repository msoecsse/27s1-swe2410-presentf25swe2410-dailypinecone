
/**
 * Rail gun tower
 */
public class RailgunTower extends Tower {
    private static final double ATTACK_RANGE = 500;
    private static final double ATTACK_COOLDOWN = 180;
    private static final double ATTACK_DAMAGE = 300;
    private static final double PROJECTILE_SPEED = 15;

    /**
     * Constructor.
     * @param x
     * @param y
     */
    public RailgunTower(double x, double y) {
        super(x, y, ATTACK_RANGE, ATTACK_COOLDOWN, ATTACK_DAMAGE, "file:images/railgunturret.png");
    }

    /**
     * Tower Attack Function.
     * @param target
     * @param pool
     */
    @Override
    public void attack(Enemy target, ProjectilePool pool) {
        Projectile projectile = pool.acquire();
        projectile.launch(this.x, this.y, target, ATTACK_DAMAGE, PROJECTILE_SPEED);
    }
}
