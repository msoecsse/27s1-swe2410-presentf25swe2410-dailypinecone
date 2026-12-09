/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

public class TankEnemy extends Enemy {
    public static final double HEALTH = 250;
    public static final double SPEED = 45;
    private static final String SPRITE_FILE = "file:src/images/enemytank.png";

    public TankEnemy(Path path) {
        super(path, HEALTH, SPEED);
    }

    @Override
    public String getSpriteFile() {
        return SPRITE_FILE;
    }
}
