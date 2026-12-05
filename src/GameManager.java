import javafx.scene.layout.Pane;

/**
 * Game Manager class.
 */
public class GameManager {
    //Variables that control game flow
    private int gameTick = 0;
    private boolean gameOver = false;

    //JavaFX objects
    private final Pane gamePane;
    private final Controller controller;

    // Tower and Enemy Managers
    private final TowerManager towerManager;
    private final EnemyManager enemyManager;
    private final WaveManager waveManager;

    private static final int STARTING_LIVES = 3;
    private static final double DT = Controller.MILLISECONDS_PER_STEP / 1000.0;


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
        this.enemyManager = new EnemyManager(waveManager, enemyLayer);

        // Towers search the same live list the WaveManager updates.
        this.towerManager = new TowerManager(waveManager.getEnemies());

        controller.updateHud(waveManager.getLives(), waveManager.getWave());
    }

    /**
     * Run game logic constantly.
     */
    public void step(){
        if (!gameOver) {
            gameTick++;
            towerManager.step(gameTick);
            enemyManager.step();
            waveManager.update(DT);

            controller.updateHud(waveManager.getLives(), waveManager.getWave());
            if (waveManager.isGameOver()){
                gameOver = true;
                controller.showGameOver();
            }
        }
    }
}
