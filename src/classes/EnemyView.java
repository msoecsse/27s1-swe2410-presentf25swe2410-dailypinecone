/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Classes.Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

package classes;

import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.HashMap;
import java.util.Map;

/**
 * Classes.Enemy View class updating and maintaining the images of the enemy class.
 */
public class EnemyView {
    private static final double SPRITE_SIZE = 70;
    private static final double BAR_WIDTH = 50;
    private static final double BAR_HEIGHT = 6;

    // Each image file is loaded once and shared by every enemy of that type.
    private static final Map<String, Image> IMAGE_CACHE = new HashMap<>();

    private final Enemy enemy;
    private final Group node = new Group();
    private final Rectangle healthFill;

    /**
     * Classes.EnemyView constructor.
     * @param enemy the kind of enemy
     */
    public EnemyView(Enemy enemy) {
        this.enemy = enemy;

        Image image = loadImage(enemy.getSpriteFile());
        if (image != null) {
            ImageView sprite = new ImageView(image);
            sprite.setPreserveRatio(true);
            sprite.setFitWidth(SPRITE_SIZE);
            sprite.setTranslateX(-SPRITE_SIZE / 2);
            sprite.setTranslateY(-SPRITE_SIZE * image.getHeight() / image.getWidth() / 2);
            node.getChildren().add(sprite);
        }

        // Health bar
        final int twelve = 12;
        final int fifteen = 15;
        final int twentyFive = 25;
        final double pointEightFive = .85;
        double barY = -SPRITE_SIZE / 2 - twelve;
        Rectangle healthTrack = new Rectangle(-BAR_WIDTH / 2, barY, BAR_WIDTH, BAR_HEIGHT);
        healthTrack.setFill(Color.rgb(fifteen, fifteen, twentyFive, pointEightFive));

        healthFill = new Rectangle(-BAR_WIDTH / 2, barY, BAR_WIDTH, BAR_HEIGHT);
        healthFill.setFill(Color.web("#00f0ff"));

        node.getChildren().addAll(healthTrack, healthFill);
        update();
    }

    /**
     * Running every frame.
     */
    public void update() {
        node.setLayoutX(enemy.getX());
        node.setLayoutY(enemy.getY());
        healthFill.setWidth(BAR_WIDTH * enemy.getHealth() / enemy.getMaxHealth());
    }

    public Group getNode() {
        return node;
    }

    private static Image loadImage(String file) {
        if (file == null) {
            return null;
        }
        Image cached = IMAGE_CACHE.get(file);
        if (cached != null) {
            return cached;
        }
        try {
            Image image = new Image(file);
            if (!image.isError()) {
                IMAGE_CACHE.put(file, image);
                return image;
            }
        } catch (IllegalArgumentException e) {
            // Bad URL: no sprite will be drawn.
        }
        return null;
    }
}