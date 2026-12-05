import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.AnchorPane;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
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

    private Timeline gameTimeLine;
    static final double MILLISECONDS_PER_STEP = 1000.0 / 30;

    /*
     * Projectile pool
     */
    private ProjectilePool projectilePool = new ProjectilePool();


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        GameManager gameManager = new GameManager(this, gamePane);

        // Set up timeline
        gameTimeLine = new Timeline();
        Duration duration = Duration.millis(MILLISECONDS_PER_STEP);

        // Runs at the end of every frame
        EventHandler<ActionEvent> onStepEnd = (ActionEvent event) -> {
            gameManager.step();
        };

        KeyFrame keyFrame = new KeyFrame(duration, onStepEnd);
        gameTimeLine.getKeyFrames().add(keyFrame);
        gameTimeLine.setCycleCount(Timeline.INDEFINITE);
        gameTimeLine.play();

        // Temp placement
        // BasicTower tower = new BasicTower(115, 135);
        // towers.add(tower);

        // RailgunTower railgunTower = new RailgunTower( 260, 120);

        // gamePane.getChildren().add(tower.getTowerGraphic());
        // gamePane.getChildren().add(railgunTower.getTowerGraphic());
    }
    /**
     * Refreshes the lives and wave labels.
     */
    public void updateHud(int lives, int waveNumber) {
        life.setText(String.valueOf(Math.max(lives, 0)));
        wave.setText(String.valueOf(waveNumber));
    }

    /**
     * Stops the game and shows a game over message.
     */
    public void showGameOver() {
        gameTimeLine.stop();

        Text gameOver = new Text("GAME OVER");
        gameOver.setFont(Font.font(96));
        gameOver.setFill(Color.web("#ff2a2a"));
        gameOver.setLayoutX(380);
        gameOver.setLayoutY(380);
        gamePane.getChildren().add(gameOver);
    }
}
