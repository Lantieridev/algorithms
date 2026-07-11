package ar.edu.utn.frc.tup.algorithms.windowscore;

public enum Direction {
    NORTH, EAST, SOUTH, WEST;

    public boolean isNextClockwise(Direction other) {
        return other != null && (this.ordinal() + 1) % 4 == other.ordinal();
    }
}
