/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Classes.Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

package classes;

import javafx.scene.layout.Pane;

/**
 * Game Manager class.
 */
public class GameManager {
    // Lives and DT
    private static final int STARTING_LIVES = 3;
    private static final double DT = Controller.MILLISECONDS_PER_STEP / 1000.0;

    // Variables that control game flow
    private int gameTick = 0;
    private boolean gameOver = false;

    // JavaFX objects
    private final Pane gamePane;
    private final Controller controller;

    // Classes.Tower and Classes.Enemy Managers
    private final TowerManager towerManager;
    private final EnemyManager enemyManager;
    private final WaveManager waveManager;

    private ProjectilePool projectilePool;

    /**
     * Game Manager Constructor.
     * @param controller
     * @param gamePane
     */
    public GameManager(Controller controller, Pane gamePane){
        this.controller = controller;
        this.gamePane = gamePane;

        this.waveManager = new WaveManager(Path.createDefaultPath(), STARTING_LIVES);

        Pane enemyLayer = new Pane();
        enemyLayer.setMouseTransparent(true);
        gamePane.getChildren().add(enemyLayer);

        Pane projectileLayer = new Pane();
        projectileLayer.setMouseTransparent(true);
        gamePane.getChildren().add(projectileLayer);
        this.projectilePool = new ProjectilePool(projectileLayer);

        this.enemyManager = new EnemyManager(waveManager, enemyLayer);

        // Towers search the same live list the Classes.WaveManager updates.
        this.towerManager = new TowerManager(waveManager.getEnemies(), projectilePool, gamePane);

        // Update hud for lives and wave
        controller.updateHud(waveManager.getLives(), waveManager.getWave());
    }

    /**
     * Add tower.
     * @param tower
     */
    public void addTower(Tower tower){
        towerManager.addTower(tower);
    }

    /**
     * Remove Classes.Tower.
     * @param tower
     */
    public void removeTower(Tower tower) {
        towerManager.removeTower(tower);
    }

    /**
     * Run game logic constantly.
     */
    public void step(){
        if (!gameOver) {
            gameTick++;

            // Step for Classes.Tower, projectile, enemy, and wave
            towerManager.step(gameTick);
            projectilePool.update(DT);
            enemyManager.step();
            waveManager.update(DT);

            // Update lives and wave
            controller.updateHud(waveManager.getLives(), waveManager.getWave());

            // toggle game over
            if (waveManager.isGameOver()){
                gameOver = true;
                controller.showGameOver();
            }
        }
    }
}
