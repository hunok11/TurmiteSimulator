package view;

import model.Grid;
import model.Turmite;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

public class SimulationPanel extends JPanel {
    private Grid grid;
    private Turmite turmite;

    public SimulationPanel(Grid grid, Turmite turmite) {
        this.grid = grid;
        this.turmite = turmite;
    }

    // Rács és turmite kirajzolása
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (grid == null || turmite == null) return;

        int cellSize = 10;

        for (int x = 0; x < grid.getWidth(); x++) {
            for (int y = 0; y < grid.getHeight(); y++) {
                Color c = grid.getColor(x, y);
                if (c == null) c = Color.WHITE;

                g.setColor(c);
                g.fillRect(x * cellSize, y * cellSize, cellSize, cellSize);

                g.setColor(new Color(220, 220, 220));
                g.drawRect(x * cellSize, y * cellSize, cellSize, cellSize);
            }
        }
        g.setColor(Color.RED);
        int tx = turmite.getX() * cellSize;
        int ty = turmite.getY() * cellSize;
        g.fillOval(tx, ty, cellSize, cellSize);
    }
    // Frissíti a panelt
    public void refresh() {
        repaint();
    }
}
