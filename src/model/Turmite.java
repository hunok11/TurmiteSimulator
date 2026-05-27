package model;

public class Turmite {
    private int x;
    private int y;
    private Direction dir;
    private int state;

    public Turmite(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        this.dir = Direction.NORTH;
        this.state = 0;
    }
    // Koordináták frissítése az aktuális irány alapján
    public void moveForward() {
        if (dir==Direction.NORTH){
            y--;
        } else if (dir==Direction.EAST){
            x++;
        } else if (dir==Direction.SOUTH){
            y++;
        } else if (dir==Direction.WEST){
            x--;
        }
    }
    // Getters/Setters: dir, state, x, y...
    public int getX() {
        return x;
    }

    public Direction getDir() {
        return dir;
    }

    public int getY() {
        return y;
    }

    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
    }

    public void setDir(Direction dir) {
        this.dir = dir;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setX(int x) {
        this.x = x;
    }

}
