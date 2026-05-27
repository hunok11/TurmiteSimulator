package model;

import java.awt.Color;

public class Grid {
    private Color[][] cells;
    private int width;
    private int height;

    public Grid(int width, int height) {
        this.width = width;
        this.height = height;
        this.cells = new Color[width][height];
        initGrid();
    }
    // Rács inicializálása alapértelmezett színnel
    public void initGrid() {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                cells[x][y] = Color.WHITE; // Alapértelmezett szín
            }
        }
    }
    // Ellenőrzi, hogy a koordináta a rácson belül van-e
    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    public Color getColor(int x, int y) {
        if (isValidPosition(x, y)) {
            return cells[x][y];
        }
        return Color.BLACK; // Fallback
    }

    public void setColor(int x, int y, Color color) {
        if (isValidPosition(x, y)) {
            cells[x][y] = color;
        }
    }
    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
