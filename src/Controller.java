import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.AnchorPane;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.util.Duration;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class Controller implements Initializable {
    /*
     * Java FX elements
     */
    @FXML
    private AnchorPane gamePane;
    @FXML
    private Label life;
    @FXML
    private Label wave;

    /*
     * Tower and Enemy Lists
     */
    private List<Tower> towers = new ArrayList<>();
    private List<Enemy> enemies = new ArrayList<>();

    private Timeline gameTimeLine;
    private static final double MILLISECONDS_PER_STEP = 1000.0 / 30;

    /*
     * Projectile pool
     */
    private ProjectilePool projectilePool = new ProjectilePool();

    /*
    * gameplay values
     */
    private int lifes = 3;
    private int waves = 0;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        GameManager gameManager = new GameManager();

        // Set up timeline
        gameTimeLine = new Timeline();
        Duration duration = Duration.millis(MILLISECONDS_PER_STEP);

        EventHandler<ActionEvent> onStepEnd = (ActionEvent event) -> {
            gameManager.step();
        };

        KeyFrame keyFrame = new KeyFrame(duration, onStepEnd);
        gameTimeLine.getKeyFrames().add(keyFrame);
        gameTimeLine.setCycleCount(Timeline.INDEFINITE);
        gameTimeLine.play();

        Path path = new Path();
        WaveManager waveManager = new WaveManager(Path.createDefaultPath(),3);

        // Temp placement
        BasicTower tower = new BasicTower(115, 135);
        towers.add(tower);

        RailgunTower railgunTower = new RailgunTower( 260, 120);

        gamePane.getChildren().add(tower.getTowerGraphic());
        gamePane.getChildren().add(railgunTower.getTowerGraphic());
    }
}
