import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public abstract class Tower {
    protected double x;
    protected double y;
    protected double attackRange;
    protected double attackCooldown;
    protected double attackDamage;
    protected String file;

    private ImageView towerSprite;
    private Pane towerImageBox;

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

    private void createGraphics(String filename) {
        final int imageWidth = 200;
        towerSprite = new javafx.scene.image.ImageView(
                new Image(filename)
        );
        towerSprite.setPreserveRatio(true);
        towerSprite.setFitWidth(imageWidth);
        towerImageBox = new VBox();
        towerImageBox.getChildren().add(towerSprite);
    }

    public Pane getTowerGraphic(){
        towerImageBox.setLayoutX(x);
        towerImageBox.setLayoutY(y);
        return towerImageBox;
    }

    public abstract void attack(Enemy target, ProjectilePool pool);
}
