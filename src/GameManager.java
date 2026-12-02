public class GameManager {

    //Variables that control game flow
    private int gameTick = 0;
    private boolean gameOver = false;

    private TowerManager towerManager = new TowerManager();
    public void step(){
        gameTick++;
        towerManager.step();
    }
}
