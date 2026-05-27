package model;

public enum Direction {
    NORTH, EAST, SOUTH, WEST;

    // Mozgatásra fordulás (segédfüggvény)
    public Direction turn(TurnType type) {
        if (type == TurnType.LEFT) {
            switch (this) {
                case NORTH: return WEST;
                case EAST: return NORTH;
                case SOUTH: return EAST;
                case WEST: return SOUTH;
            }
        } else if (type == TurnType.RIGHT) {
            switch (this) {
                case NORTH: return EAST;
                case EAST: return SOUTH;
                case SOUTH: return WEST;
                case WEST: return NORTH;
            }
        } else if (type == TurnType.STRAIGHT) {
            return this;
        } else if (type == TurnType.U_TURN) {
            switch (this) {
                case NORTH: return SOUTH;
                case EAST: return WEST;
                case SOUTH: return NORTH;
                case WEST: return EAST;
            }
        }
        return this;
    }
}
