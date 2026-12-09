/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.HashMap;
import java.util.Map;

public class EnemyView {
    private static final double SPRITE_SIZE = 70;
    private static final double BAR_WIDTH = 50;
    private static final double BAR_HEIGHT = 6;

    // Each image file is loaded once and shared by every enemy of that type.
    private static final Map<String, Image> IMAGE_CACHE = new HashMap<>();

    private final Enemy enemy;
    private final Group node = new Group();
    private final Rectangle healthFill;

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
        double barY = -SPRITE_SIZE / 2 - 12;
        Rectangle healthTrack = new Rectangle(-BAR_WIDTH / 2, barY, BAR_WIDTH, BAR_HEIGHT);
        healthTrack.setFill(Color.rgb(15, 15, 25, 0.85));

        healthFill = new Rectangle(-BAR_WIDTH / 2, barY, BAR_WIDTH, BAR_HEIGHT);
        healthFill.setFill(Color.web("#00f0ff"));

        node.getChildren().addAll(healthTrack, healthFill);
        update();
    }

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