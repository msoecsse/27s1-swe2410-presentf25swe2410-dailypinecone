/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Classes.Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

package classes;

/**
 * Drone enemy type, inherits from Classes.Enemy.
 */
public class DroneEnemy extends Enemy {
    /**
     * Health of the drone.
     */
    public static final double HEALTH = 50;
    /**
     * Speed of Drone.
     */
    public static final double SPEED = 120;
    private static final String SPRITE_FILE = "file:src/images/enemydrone.png";

    /**
     * Drone constructor.
     * @param path direction the drone travels (the path is the board)
     */
    public DroneEnemy(Path path) {
        super(path, HEALTH, SPEED);
    }

    @Override
    public String getSpriteFile() {
        return SPRITE_FILE;
    }
}
