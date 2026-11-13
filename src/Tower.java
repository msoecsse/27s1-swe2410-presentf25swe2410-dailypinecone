public abstract class Tower {
    protected double x;
    protected double y;
    protected double attackRange;
    protected double attackCooldown;

    public abstract void attack(Enemy target, ProjectilePool pool);
}
