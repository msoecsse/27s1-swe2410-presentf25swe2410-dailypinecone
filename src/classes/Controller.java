package classes;
/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Classes.Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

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
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

/**
 * Classes.Controller class, handles timeline and button logic.
 */
public class Controller implements Initializable {
    /**
     * Milliseconds per step.
     */
    public static final double MILLISECONDS_PER_STEP = 1000.0 / 30;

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

    /*
     * Classes.Tower Locations
     */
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

    /*
     * Classes.Tower spawn type
     */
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

    /*
     * Classes.Tower map
     */
    private Map<Button, Tower> placedTowers = new HashMap<>();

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
     * Refreshes lives and wave numbers.
     * @param lives the number of lives
     * @param waveNumber the wave number
     */
    public void updateHud(int lives, int waveNumber) {
        life.setText(String.valueOf(Math.max(lives, 0)));
        wave.setText(String.valueOf(waveNumber));
    }

    /**
     * Open menu, when tower placement button is pressed.
     * @param event button press
     */
    public void openMenu(ActionEvent event){
        selectedLocation = (Button) event.getSource();
        purchaseMenu.setVisible(true);
    }

    /**
     * Add tower to game pane.
     * @param event button press
     */
    public void addTower(ActionEvent event){
        final double offSet = 30;

        // Disable menu
        purchaseMenu.setVisible(false);

        // Get x and y position of button - offset
        double x = selectedLocation.getLayoutX() - offSet;
        double y = selectedLocation.getLayoutY() - offSet;

        // Get choosen tower type
        final Node source = (Node) event.getSource();
        String type = source.getId();

        // Create empty tower
        Tower newTower = null;

        // Set based on button pressed for tower selection
        switch (type) {
            case "basic":
                newTower = new BasicTower(x, y);
                break;
            case "ice":
                newTower = new FreezeTower(x, y);
                break;
            case "greenOrb":
                newTower = new GreenOrbTower(x, y);
                break;
            case "railGun":
                newTower = new RailgunTower(x, y);
                break;
        }

        if (newTower == null){
            return;
        }

        // Get old tower
        Tower oldTower = placedTowers.get(selectedLocation);

        // If exists, remove
        if (oldTower != null){
            gameManager.removeTower(oldTower);
        }

        // Place new tower in place
        gameManager.addTower(newTower);

        // Add tower to hashmap
        placedTowers.put(selectedLocation, newTower);
    }

    /**
     * Stops the game and shows a game over message.
     */
    public void showGameOver() {
        final int fontNumber = 96;
        final int dimensions = 380;

        gameTimeLine.stop();

        Text gameOver = new Text("GAME OVER");
        gameOver.setFont(Font.font(fontNumber));
        gameOver.setFill(Color.web("#ff2a2a"));
        gameOver.setLayoutX(dimensions);
        gameOver.setLayoutY(dimensions);
        gamePane.getChildren().add(gameOver);
    }
}
