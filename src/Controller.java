import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.util.Duration;

import java.net.URL;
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

    @FXML
    private AnchorPane purchaseMenu;

    // Tower Locations
    @FXML
    private Button towerLoc1;
    @FXML
    private Button towerLoc2;
    @FXML
    private Button towerLoc3;
    @FXML
    private Button towerLoc4;
    @FXML
    private Button towerLoc5;
    @FXML
    private Button towerLoc6;
    @FXML
    private Button towerLoc7;
    @FXML
    private Button towerLoc8;

    private Button selectedLocation;

    // Spawn Tower type
    @FXML
    private Button basic;
    @FXML
    private Button ice;
    @FXML
    private Button greenOrb;
    @FXML
    private Button railGun;

    private GameManager gameManager;

    private Timeline gameTimeLine;
    static final double MILLISECONDS_PER_STEP = 1000.0 / 30;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Create Game Manager
        gameManager = new GameManager(this, gamePane);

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
    }

    /**
     * Refreshes the lives and wave labels.
     */
    public void updateHud(int lives, int waveNumber) {
        life.setText(String.valueOf(Math.max(lives, 0)));
        wave.setText(String.valueOf(waveNumber));
    }

    /**
     * Open Menu.
     */
    public void openMenu(ActionEvent event){
        selectedLocation = (Button) event.getSource();
        purchaseMenu.setVisible(true);
    }

    /**
     * Add tower into game field.
     */
    public void addTower(ActionEvent event){
        final double offSet = 30;
        purchaseMenu.setVisible(false);
        double x = selectedLocation.getLayoutX() - offSet;
        double y = selectedLocation.getLayoutY() - offSet;
        final Node source = (Node) event.getSource();
        String type = source.getId();
        switch (type) {
            case "basic":
                gameManager.addTower(new BasicTower(x, y));
                return;
            case "ice":
                gameManager.addTower(new FreezeTower(x, y));
                return;
            case "greenOrb":
                gameManager.addTower(new GreenOrbTower(x, y));
                return;
            case "railGun":
                gameManager.addTower(new RailgunTower(x, y));
                return;
        }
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
