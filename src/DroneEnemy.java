public class DroneEnemy extends Enemy {
    public static final double HEALTH = 50;
    public static final double SPEED = 120;
    private static final String SPRITE_FILE = "file:src/images/enemydrone.png";

    public DroneEnemy(Path path) {
        super(path, HEALTH, SPEED);
    }

    @Override
    public String getSpriteFile() {
        return SPRITE_FILE;
    }
}
