
/**
 * Basic Tower.
 */
public class BasicTower extends Tower {
    private static final double ATTACK_RANGE = 300;
    private static final double ATTACK_COOLDOWN = 30;
    private static final double ATTACK_DAMAGE = 100;
    private static final double PROJECTILE_SPEED = 15;

    /**
     * Constructor.
     * @param x
     * @param y
     */
    public BasicTower(double x, double y) {
        super(x, y, ATTACK_RANGE, ATTACK_COOLDOWN, ATTACK_DAMAGE, "file:images/basicturret.png");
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
