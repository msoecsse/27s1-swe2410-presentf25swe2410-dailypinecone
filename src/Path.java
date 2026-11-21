import java.util.ArrayList;
import java.util.List;

/**
 * An ordered list of waypoints that enemies follow from spawn to exit.
 */
public class Path {


    private final List<double[]> waypoints = new ArrayList<>();

    public void addWaypoint(double x, double y) {
        waypoints.add(new double[] {x, y});
    }

    public double getX(int index) {
        return waypoints.get(index)[0];
    }

    public double getY(int index) {
        return waypoints.get(index)[1];
    }

    public int size() {
        return waypoints.size();
    }

    /**
     * Placeholder path for testing. Replace the coordinates with the ones
     * that match the real map once the map graphics are finalized.
     */
    public static Path createDefaultPath() {
        Path path = new Path();
        path.addWaypoint(0, 100);
        path.addWaypoint(300, 100);
        path.addWaypoint(300, 300);
        path.addWaypoint(100, 300);
        path.addWaypoint(100, 500);
        path.addWaypoint(700, 500);
        return path;
    }
}