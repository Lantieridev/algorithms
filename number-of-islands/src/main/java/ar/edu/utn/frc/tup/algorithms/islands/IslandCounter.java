package ar.edu.utn.frc.tup.algorithms.islands;

public final class IslandCounter {

    private static final int LAND = 1;

    private IslandCounter() {
    }

    public static int count(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int islands = 0;

        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (isLand(grid, row, col) && !visited[row][col]) {
                    islands++;
                    flood(grid, visited, row, col);
                }
            }
        }

        return islands;
    }

    private static void flood(int[][] grid, boolean[][] visited, int row, int col) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
            return;
        }
        if (visited[row][col] || !isLand(grid, row, col)) {
            return;
        }

        visited[row][col] = true;

        flood(grid, visited, row - 1, col);
        flood(grid, visited, row + 1, col);
        flood(grid, visited, row, col - 1);
        flood(grid, visited, row, col + 1);
    }

    private static boolean isLand(int[][] grid, int row, int col) {
        return grid[row][col] == LAND;
    }
}
