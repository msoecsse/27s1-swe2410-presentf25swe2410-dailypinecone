public class Projectile {
    private double x;
    private double y;
    private double damage;
    private double speed;
    private boolean active;

    public Projectile(double x, double y, double damage, double speed) {
        this.x = x;
        this.y = y;
        this.damage = damage;
        this.speed = speed;
    }

    public void update(double dt) {
        // TODO
    }

    public void activate() {
        active = true;
    }

    public void deactivate() {
        active = false;
    }

    public boolean isActive() {
        return active;
    }
}
