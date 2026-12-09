/*
 * Course: SWE-2410-131
 * Date: 12/8/26
 * Project: Tower Defense Object Pool
 * Names: Connor, Mark, Seth
 */

public abstract class Enemy {
    protected double x;
    protected double y;
    protected double health;
    protected double maxHealth;
    protected double speed;

    protected final Path path;
    protected int waypointIndex;
    protected boolean reachedEnd;

    protected Enemy(Path path, double health, double speed){
        this.path = path;
        this.health = health;
        this.maxHealth = health;
        this.speed = speed;
        this.x = path.getX(0);
        this.y = path.getY(0);
        this.waypointIndex = 1;
        this.reachedEnd = path.size() <= 1;
    }

    /**
     * Moving enemy closer to each way point
     * @param dt distance traveled
     */
    public void update(double dt){
        if (isAlive() && !reachedEnd){
            double remaining = speed * dt;
            while (remaining > 0 && !reachedEnd){
                double targetX = path.getX(waypointIndex);
                double targetY = path.getY(waypointIndex);
                double dx = targetX - x;
                double dy = targetY - y;
                double distance = Math.sqrt(dx * dx + dy*dy);

                if (distance <= remaining) {
                    x = targetX;
                    y = targetY;
                    remaining -= distance;
                    waypointIndex++;
                    if (waypointIndex >= path.size()){
                        reachedEnd = true;
                    }
                } else {
                    x += dx/distance * remaining;
                    y += dy / distance * remaining;
                    remaining = 0;
                }
            }
        }
    }

    public void takeDamage(double damage) {
        health = Math.max(health - damage, 0);
    }

    public boolean isAlive() {
        return health > 0;
    }

    public boolean hasReachedEnd(){
        return reachedEnd;
    }

    public double getX(){
        return x;
    }

    public double getY() {
        return y;
    }

    public double getHealth(){
        return health;
    }

    public double getMaxHealth(){
        return maxHealth;
    }

    public double getSpeed(){
        return speed;
    }

    //For freeze tower if we get to it idk
    public void setSpeed(double speed){
        this.speed = speed;
    }

    public abstract String getSpriteFile();

}
