package ar.edu.utn.frc.tup.algorithms.windowscore;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DirectionTest {

    @Test
    void rotatesClockwiseThroughAllFourDirections() {
        assertTrue(Direction.NORTH.isNextClockwise(Direction.EAST));
        assertTrue(Direction.EAST.isNextClockwise(Direction.SOUTH));
        assertTrue(Direction.SOUTH.isNextClockwise(Direction.WEST));
        assertTrue(Direction.WEST.isNextClockwise(Direction.NORTH));
    }

    @Test
    void rejectsNonAdjacentDirection() {
        assertFalse(Direction.NORTH.isNextClockwise(Direction.SOUTH));
    }

    @Test
    void rejectsNullDirection() {
        assertFalse(Direction.NORTH.isNextClockwise(null));
    }
}
