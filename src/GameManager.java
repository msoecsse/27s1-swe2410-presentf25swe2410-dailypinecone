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
    private TowerManager towerManager;

    /**
     * Game Manager Constructor.
     * @param controller
     * @param gamePane
     */
    public GameManager(Controller controller, Pane gamePane){
        this.controller = controller;
        this.gamePane = gamePane;

        this.towerManager = new TowerManager();
    }

    /**
     * Run game logic constantly.
     */
    public void step(){
        gameTick++;
        towerManager.step(gameTick);
    }
}
