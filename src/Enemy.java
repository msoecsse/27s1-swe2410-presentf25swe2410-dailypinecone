public abstract class Enemy {
    protected double x;
    protected double y;
    protected double health;
    protected double speed;

    public abstract void update(double dt);

    public void takeDamage(double damage) {
        health = Math.max(health - damage, 0);
    }

    public boolean isAlive() {
        return health > 0;
    }
}
