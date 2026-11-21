public class TankEnemy extends Enemy {
    public static final double HEALTH = 250;
    public static final double SPEED = 45;

    public TankEnemy(Path path) {
        super(path, HEALTH, SPEED);
    }

}
