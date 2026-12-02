/**
 * Freeze Tower.
 */
public class FreezeTower extends Tower {
    private static final double ATTACK_RANGE = 300;
    private static final double ATTACK_COOLDOWN = 0.8;
    private static final double ATTACK_DAMAGE = 75;

    /**
     * Constructor.
     * @param x
     * @param y
     */
    public FreezeTower(double x, double y) {
        super(x, y, ATTACK_RANGE, ATTACK_COOLDOWN, ATTACK_DAMAGE, "file:images/freezeturret.png");
    }

    @Override
    public void attack(Enemy target, ProjectilePool pool) {

    }
}
