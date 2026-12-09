/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 * Base Tower Class.
 */
public abstract class Tower {
    protected double x;
    protected double y;
    protected double attackRange;
    protected double attackCooldown;
    protected double attackDamage;
    protected Enemy target;
    protected String file;

    private ImageView towerSprite;
    private Pane towerImageBox;

    /**
     * Tower Constructor.
     * @param x
     * @param y
     * @param attackRange
     * @param attackCooldown
     * @param attackDamage
     * @param file
     */
    public Tower(double x, double y,
                 double attackRange, double attackCooldown, double attackDamage,
                 String file){
        this.x = x;
        this.y = y;
        this.attackRange = attackRange;
        this.attackCooldown = attackCooldown;
        this.attackDamage = attackDamage;
        this.file = file;

        createGraphics(file);
    }

    /**
     * Create tower graphics.
     * @param filename
     */
    private void createGraphics(String filename) {
        final int imageWidth = 100;

        towerSprite = new javafx.scene.image.ImageView(
                new Image(filename)
        );

        towerSprite.setPreserveRatio(true);
        towerSprite.setFitWidth(imageWidth);

        towerImageBox = new VBox();
        towerImageBox.getChildren().add(towerSprite);

        // Allows it so players can click on box underneath
        towerImageBox.setMouseTransparent(true);
    }

    /**
     * get tower graphic position.
     * @return tower position.
     */
    public Pane getTowerGraphic(){
        towerImageBox.setLayoutX(x);
        towerImageBox.setLayoutY(y);
        return towerImageBox;
    }

    /**
     * Tower attack.
     * @param target
     * @param pool
     */
    public abstract void attack(Enemy target, ProjectilePool pool);

    /**
     * return current target.
     * @return cureent target
     */
    public Enemy getTarget() {
        return target;
    }

    public double getCooldown(){
        return attackCooldown;
    }

    /**
     * Set target.
     * @param target
     */
    public void setTarget(Enemy target){
        this.target = target;
    }

    /**
     * Check if an enemy is in range of tower.
     * @param enemy the enemy to check
     * @return if enemy is in range
     */
    public boolean isInRange(Enemy enemy){
        double dx = getCenterX() - enemy.getX();
        double dy = getCenterY() - enemy.getY();

        return Math.pow(dx, 2) + Math.pow(dy, 2) <= Math.pow(attackRange, 2);
    }

    /**
     * Returns the x of the middle of the tower.
     * @return x of the middle of the tower
     */
    public double getCenterX() {
        return x + towerSprite.getBoundsInLocal().getWidth() / 2;
    }

    /**
     * Returns the y of the middle of the tower.
     * @return y of the middle of the tower
     */
    public double getCenterY() {
        return y + towerSprite.getBoundsInLocal().getHeight() / 2;
    }
}
