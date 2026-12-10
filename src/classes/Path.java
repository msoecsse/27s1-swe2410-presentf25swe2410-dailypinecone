/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Classes.Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

package classes;

import java.util.ArrayList;
import java.util.List;

/**
 * An ordered list of waypoints that enemies follow from spawn to exit.
 */
public class Path {
    /**
     * Map Width.
     */
    public static final double MAP_WIDTH = 1280;
    /**
     * Map Height.
     */
    public static final double MAP_HEIGHT = 720;

    private static final double MOCKUP_WIDTH = 620;
    private static final double MOCKUP_HEIGHT = 360;

    private final List<double[]> waypoints = new ArrayList<>();

    private void addMockupWaypoint(double mx, double my) {
        addWaypoint(mx * MAP_WIDTH / MOCKUP_WIDTH, my * MAP_HEIGHT / MOCKUP_HEIGHT);
    }

    /**
     * Add waypoint to path.
     * @param x
     * @param y
     */
    public void addWaypoint(double x, double y) {
        waypoints.add(new double[] {x, y});
    }

    /**
     * Get Waypoint x.
     * @param index
     * @return waypoint x loc.
     */
    public double getX(int index) {
        return waypoints.get(index)[0];
    }

    /**
     * Get y loc.
     * @param index
     * @return waypoint y loc.
     */
    public double getY(int index) {
        return waypoints.get(index)[1];
    }

    /**
     * Number of waypoints.
     * @return num of waypoints.
     */
    public int size() {
        return waypoints.size();
    }

    /**
     * Default path.
     * @return default path locations.
     */
    public static Path createDefaultPath() {
        Path path = new Path();
        path.addMockupWaypoint(-20, 297);   // spawn (off-screen left)
        path.addMockupWaypoint(117, 297);
        path.addMockupWaypoint(117, 205);
        path.addMockupWaypoint(68, 205);
        path.addMockupWaypoint(68, 73);
        path.addMockupWaypoint(220, 73);
        path.addMockupWaypoint(220, 318);
        path.addMockupWaypoint(436, 318);
        path.addMockupWaypoint(436, 65);
        path.addMockupWaypoint(559, 65);
        path.addMockupWaypoint(559, 242);
        path.addMockupWaypoint(640, 242); // exit offscreen right
        return path;
    }
}