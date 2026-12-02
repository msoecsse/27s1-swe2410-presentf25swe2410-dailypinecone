
/**
 * Rail gun tower
 */
public class RailgunTower extends Tower {
    private static final double ATTACK_RANGE = 500;
    private static final double ATTACK_COOLDOWN = 6.0;
    private static final double ATTACK_DAMAGE = 300;

    /**
     * Constructor.
     * @param x
     * @param y
     */
    public RailgunTower(double x, double y) {
        super(x, y, ATTACK_RANGE, ATTACK_COOLDOWN, ATTACK_DAMAGE, "file:images/railgunturret.png");
    }

    @Override
    public void attack(Enemy target, ProjectilePool pool) {

    }
}
