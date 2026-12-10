/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Classes.Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

package classes;

import javafx.scene.layout.Pane;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Classes.Enemy Manager class that manages all enemy related ideas.
 */
public class EnemyManager {
    private final WaveManager waveManager;
    private final Pane enemyLayer;
    private final Map<Enemy, EnemyView> views = new HashMap<>();

    /**
     * Classes.Enemy manager constructor.
     * @param waveManager Instantiating a wave manager
     * @param enemyLayer Instantiating an enemy layer pane
     */
    public EnemyManager(WaveManager waveManager, Pane enemyLayer) {
        this.waveManager = waveManager;
        this.enemyLayer = enemyLayer;
    }


    /**
     * Step called once per frame.
     */
    public void step() {
        List<Enemy> active = waveManager.getEnemies();
        // New enemies get a graphic.
        for (Enemy enemy : active) {
            if (!views.containsKey(enemy)) {
                EnemyView view = new EnemyView(enemy);
                views.put(enemy, view);
                enemyLayer.getChildren().add(view.getNode());
            }
        }
        // Enemies that are gone lose their graphic.
        Set<Enemy> activeSet = new HashSet<>(active);
        Iterator<Map.Entry<Enemy, EnemyView>> it = views.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Enemy, EnemyView> entry = it.next();
            if (!activeSet.contains(entry.getKey())) {
                enemyLayer.getChildren().remove(entry.getValue().getNode());
                it.remove();
            }
        }
        // Everyone else moves
        for (EnemyView view : views.values()) {
            view.update();
        }
    }
}