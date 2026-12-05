import java.util.ArrayList;
import java.util.List;

/**
 * Tower Manager.
 */
public class TowerManager {
    private List<Tower> towers = new ArrayList<>();
    private List<Enemy> enemies;

    public TowerManager(List<Enemy> enemies){
        this.enemies = enemies;
    }

    /**
     * Handle logic for each tower.
     * @param gameTick
     */
    public void step(int gameTick){
        for(Tower tower : towers) {
            Enemy target = tower.getTarget();

            if(target == null ||
                    !target.isAlive() ||
                    !tower.isInRange(target)||
                    target.hasReachedEnd()){
                target = findTarget(tower);
                tower.setTarget(target);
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
