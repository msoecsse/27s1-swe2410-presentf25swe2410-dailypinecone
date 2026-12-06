/**
 * Green Orb tower
 */
public class GreenOrbTower extends Tower {
    private static final double ATTACK_RANGE = 300;
    private static final double ATTACK_COOLDOWN = 90;
    private static final double ATTACK_DAMAGE = 200;
    private static final double PROJECTILE_SPEED = 15;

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
        projectile.launch(this.x, this.y, target, ATTACK_DAMAGE, PROJECTILE_SPEED);
    }
}
