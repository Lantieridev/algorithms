package ar.edu.utn.frc.tup.algorithms.islands;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class IslandCounterTest {

    @Test
    void countReturnsZeroForNullGrid() {
        assertEquals(0, IslandCounter.count(null));
    }

    @Test
    void countReturnsZeroForEmptyGrid() {
        assertEquals(0, IslandCounter.count(new int[0][0]));
    }

    @Test
    void countReturnsZeroForGridWithEmptyRow() {
        assertEquals(0, IslandCounter.count(new int[][]{{}}));
    }

    @Test
    void countReturnsZeroWhenOnlyWater() {
        int[][] grid = {
            {0, 0},
            {0, 0}
        };
        assertEquals(0, IslandCounter.count(grid));
    }

    @Test
    void countReturnsOneForSingleLandCell() {
        assertEquals(1, IslandCounter.count(new int[][]{{1}}));
    }

    @Test
    void countReturnsZeroForSingleWaterCell() {
        assertEquals(0, IslandCounter.count(new int[][]{{0}}));
    }

    @Test
    void countReturnsOneWhenFullyLand() {
        int[][] grid = {
            {1, 1},
            {1, 1}
        };
        assertEquals(1, IslandCounter.count(grid));
    }

    @Test
    void countsTwoIslandsSeparatedHorizontally() {
        int[][] grid = {
            {1, 1, 0, 1, 1},
            {1, 1, 0, 1, 1}
        };
        assertEquals(2, IslandCounter.count(grid));
    }

    @Test
    void countsIrregularLAndIShapes() {
        int[][] grid = {
            {1, 1, 1, 0},
            {0, 1, 0, 1},
            {0, 0, 0, 1}
        };
        assertEquals(2, IslandCounter.count(grid));
    }

    @Test
    void diagonalCellsAreNotConnected() {
        int[][] grid = {
            {1, 0},
            {0, 1}
        };
        assertEquals(2, IslandCounter.count(grid));
    }

    @Test
    void countsAlternatingSingleRow() {
        int[][] grid = {{1, 0, 1, 0, 1}};
        assertEquals(3, IslandCounter.count(grid));
    }

    @Test
    void countsAlternatingSingleColumn() {
        int[][] grid = {{1}, {0}, {1}, {0}, {1}};
        assertEquals(3, IslandCounter.count(grid));
    }

    @Test
    void crossShapeCountsAsOneIsland() {
        int[][] grid = {
            {0, 1, 0},
            {1, 1, 1},
            {0, 1, 0}
        };
        assertEquals(1, IslandCounter.count(grid));
    }

    @Test
    void islandSurroundedByWaterCountsAsOne() {
        int[][] grid = {
            {0, 0, 0, 0, 0},
            {0, 1, 1, 1, 0},
            {0, 1, 1, 1, 0},
            {0, 1, 1, 1, 0},
            {0, 0, 0, 0, 0}
        };
        assertEquals(1, IslandCounter.count(grid));
    }

    @Test
    void countsCheckerboardOfThirteenIslands() {
        int[][] grid = {
            {1, 0, 1, 0, 1},
            {0, 1, 0, 1, 0},
            {1, 0, 1, 0, 1},
            {0, 1, 0, 1, 0},
            {1, 0, 1, 0, 1}
        };
        assertEquals(13, IslandCounter.count(grid));
    }

    @Test
    void countDoesNotMutateInputGrid() {
        int[][] grid = {
            {1, 1, 0},
            {1, 1, 0},
            {0, 0, 0}
        };
        int[][] original = {
            {1, 1, 0},
            {1, 1, 0},
            {0, 0, 0}
        };

        IslandCounter.count(grid);

        assertArrayEquals(original, grid);
    }
}
