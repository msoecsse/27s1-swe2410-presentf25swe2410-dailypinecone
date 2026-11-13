public class Projectile {
    private double x;
    private double y;
    private double damage;
    private double speed;
    private boolean active;

    public Projectile() {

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

    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public double getDamage() {
        return damage;
    }
    public double getSpeed() {
        return speed;
    }
    public void setX(double x) {
        this.x = x;
    }
    public void setY(double y) {
        this.y = y;
    }
    public void setDamage(double damage) {
        this.damage = damage;
    }
    public void setSpeed(double speed) {
        this.speed = speed;
    }
}
