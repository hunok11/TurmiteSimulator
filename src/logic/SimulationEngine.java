package logic;

import model.*;
import java.awt.Color;

public class SimulationEngine {
    private Grid grid;
    private Turmite turmite;
    private RuleManager ruleManager;
    private boolean isRunning;

    public SimulationEngine(Grid grid, Turmite turmite, RuleManager rm) {
        this.grid = grid;
        this.turmite = turmite;
        this.ruleManager = rm;
    }
    // Egy lépés végrehajtása
    public void step() {
        Color currentColor = grid.getColor(turmite.getX(), turmite.getY());

        Rule rule = ruleManager.getRule(currentColor, turmite.getState());

        if (rule != null) {
            grid.setColor(turmite.getX(), turmite.getY(), rule.getNewColor());

            Direction newDir = turmite.getDir().turn(rule.getTurn());
            turmite.setDir(newDir);

            turmite.setState(rule.getNextState());
        }
        turmite.moveForward();
        handleBoundary();
    }
    // kezeli a rács szélén való átlépést (pl. körbefordulás)
    private void handleBoundary() {
        int x = turmite.getX();
        int y = turmite.getY();
        int width = grid.getWidth();
        int height = grid.getHeight();

        if (x < 0) turmite.setX(width - 1);
        else if (x >= width) turmite.setX(0);

        if (y < 0) turmite.setY(height - 1);
        else if (y >= height) turmite.setY(0);
    }


    public void start() { isRunning = true; }
    public void pause() { isRunning = false; }
}
