/**
 * Green Orb tower
 */
public class GreenOrbTower extends Tower {
    private static final double ATTACK_RANGE = 300;
    private static final double ATTACK_COOLDOWN = 3.0;
    private static final double ATTACK_DAMAGE = 200;

    /**
     * Constructor.
     * @param x
     * @param y
     */
    public GreenOrbTower(double x, double y) {
        super(x, y, ATTACK_RANGE, ATTACK_COOLDOWN, ATTACK_DAMAGE, "file:images/greenorbturret.png");
    }

    @Override
    public void attack(Enemy target, ProjectilePool pool) {

    }
}
