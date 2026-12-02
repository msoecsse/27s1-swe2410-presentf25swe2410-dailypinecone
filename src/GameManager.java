import javafx.scene.layout.Pane;

public class GameManager {

    //Variables that control game flow
    private int gameTick = 0;
    private boolean gameOver = false;

    //JavaFX objects
    private final Pane gamePane;
    private final Controller controller;

    private TowerManager towerManager = new TowerManager();

    public GameManager(Controller controller, Pane gamePane){
        this.controller = controller;
        this.gamePane = gamePane;
    }

    public void step(){
        gameTick++;
        towerManager.step();
    }
}
