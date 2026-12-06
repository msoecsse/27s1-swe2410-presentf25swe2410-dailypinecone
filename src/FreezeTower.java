/**
 * Freeze Tower.
 */
public class FreezeTower extends Tower {
    private static final double ATTACK_RANGE = 300;
    private static final double ATTACK_COOLDOWN = 25;
    private static final double ATTACK_DAMAGE = 75;
    private static final double PROJECTILE_SPEED = 15;

    /**
     * Constructor.
     * @param x
     * @param y
     */
    public FreezeTower(double x, double y) {
        super(x, y, ATTACK_RANGE, ATTACK_COOLDOWN, ATTACK_DAMAGE, "file:images/freezeturret.png");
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
