public class DroneEnemy extends Enemy {
    public static final double HEALTH = 50;
    public static final double SPEED = 120;

    public DroneEnemy(Path path) {
        super(path, HEALTH, SPEED);
    }
}
