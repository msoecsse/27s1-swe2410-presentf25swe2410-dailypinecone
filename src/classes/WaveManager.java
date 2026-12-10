/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Classes.Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

package classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

/**
 * Manager in charge of each wave/spawning.
 */
public class WaveManager {

    private static final double SPAWN_INTERVAL = 1.0;

    private static final double WAVE_DELAY = 4.0;          // seconds between waves
    private static final int BASE_ENEMY_COUNT = 5;
    private static final int ENEMIES_ADDED_PER_WAVE = 3;

    private final Path path;
    private final List<Enemy> enemies = new ArrayList<>();

    private int lives;
    private int wave = 0;
    private int spawnedThisWave = 0;
    private int enemiesInWave = 0;
    private double spawnTimer = 0;
    private double waveDelayTimer = 0;
    private boolean waveActive = false;

    /**
     * Wave Manager constructor.
     * @param path Classes.Path the enemies must follow
     * @param startingLives the amount of lives of the player
     */
    public WaveManager(Path path, int startingLives) {
        this.path = path;
        this.lives = startingLives;
    }

    /**
     * Updating the state of the game.
     * @param dt time
     */
    public void update(double dt) {
        if (!isGameOver()) {
            updateSpawning(dt);
            updateEnemies(dt);
        }
    }

    /**
     * Updates the spawning of the enemies.
     * @param dt time
     */
    private void updateSpawning(double dt) {
        if (waveActive) {
            if (spawnedThisWave < enemiesInWave) {
                spawnTimer += dt;
                if (spawnTimer >= SPAWN_INTERVAL) {
                    spawnTimer -= SPAWN_INTERVAL;
                    spawnEnemy();
                }
            } else if (enemies.isEmpty()) {
                // Everything spawned and everything cleared.
                waveActive = false;
                waveDelayTimer = 0;
            }
        } else {
            waveDelayTimer += dt;
            // First wave starts immediately; later waves wait for WAVE_DELAY.
            if (waveDelayTimer >= WAVE_DELAY) {
                startNextWave();
            }
        }
    }

    private void startNextWave() {
        wave++;
        enemiesInWave = BASE_ENEMY_COUNT + (wave - 1) * ENEMIES_ADDED_PER_WAVE;
        spawnedThisWave = 0;
        spawnTimer = SPAWN_INTERVAL; // spawn the first enemy right away
        waveActive = true;
    }

    private void spawnEnemy() {
        // From wave 2 on, every third enemy is a tank.
        boolean tank = wave >= 2 && spawnedThisWave % 3 == 2;
        enemies.add(tank ? new TankEnemy(path) : new DroneEnemy(path));
        spawnedThisWave++;
    }

    private void updateEnemies(double dt) {
        Iterator<Enemy> it = enemies.iterator();
        while (it.hasNext()) {
            Enemy enemy = it.next();
            enemy.update(dt);

            if (!enemy.isAlive()) {
                it.remove();
            } else if (enemy.hasReachedEnd()) {
                lives--;
                it.remove();
            }
        }
    }

    /**
     * Live list of active enemies. Towers read this to find targets.
     * @return list of enemies
     */
    public List<Enemy> getEnemies() {
        return enemies;
    }

    public int getLives() {
        return lives;
    }

    public int getWave() {
        return wave;
    }


    public boolean isGameOver() {
        return lives <= 0;
    }
}

