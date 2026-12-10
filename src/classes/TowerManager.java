/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Classes.Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

package classes;

import javafx.scene.layout.Pane;
import java.util.ArrayList;
import java.util.List;

/**
 * Classes.Tower Manager.
 */
public class TowerManager {
    private List<Tower> towers = new ArrayList<>();
    private List<Enemy> enemies;
    private ProjectilePool pool;
    private Pane gamepane;

    /**
     * Classes.Tower manaager constructor.
     * @param enemies
     * @param pool
     * @param gamepane
     */
    public TowerManager(List<Enemy> enemies, ProjectilePool pool, Pane gamepane){
        this.enemies = enemies;
        this.pool = pool;
        this.gamepane = gamepane;
    }

    /**
     * Add tower to game.
     * @param tower
     */
    public void addTower(Tower tower){
        towers.add(tower);
        gamepane.getChildren().add(tower.getTowerGraphic());
    }

    /**
     * Remove tower from game.
     * @param tower
     */
    public void removeTower(Tower tower){
        towers.remove(tower);
        gamepane.getChildren().remove(tower.getTowerGraphic());
    }

    /**
     * Classes.Tower game logic.
     * @param gameTick
     */
    public void step(int gameTick){
        for(Tower tower : towers) {
            Enemy target = tower.getTarget();

            // Set enemy
            if(target == null ||
                    !target.isAlive() ||
                    !tower.isInRange(target)||
                    target.hasReachedEnd()){
                target = findTarget(tower);
                tower.setTarget(target);
            }

            // Attack based on tick and cooldown
            if(gameTick % tower.getCooldown() == 0 && target != null) {
                tower.attack(target, pool);
            }
        }
    }

    /**
     * Find a target.
     * @param tower
     * @return target
     */
    private Enemy findTarget(Tower tower){
        for(Enemy enemy : enemies){
            if(enemy.isAlive() && tower.isInRange(enemy)){
                return enemy;
            }
        }
        return null;
    }
}
