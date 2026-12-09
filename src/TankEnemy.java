/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

/**
 * Tank Enemy class.
 */
public class TankEnemy extends Enemy {
    /**
     * Health of the tank.
     */
    public static final double HEALTH = 250;
    /**
     * Speed of tank.
     */
    public static final double SPEED = 45;
    private static final String SPRITE_FILE = "file:src/images/enemytank.png";

    /**
     * Tank constructor with path.
     * @param path path of the board the tank travels on
     */
    public TankEnemy(Path path) {
        super(path, HEALTH, SPEED);
    }

    @Override
    public String getSpriteFile() {
        return SPRITE_FILE;
    }
}
