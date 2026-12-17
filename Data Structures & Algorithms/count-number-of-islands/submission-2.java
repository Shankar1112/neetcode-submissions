class Solution {
    public int numIslands(char[][] grid) {
        int numIslands = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '1') {
                    numIslands++;
                    dfs(i, j, grid);
                }
            }
        }

        return numIslands;
    }

    void dfs(int row, int col, char[][] grid) {
        grid[row][col] = '0';

        int[][] dirs = new int[][] {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        for (int[] dir: dirs) {
            int newRow = dir[0] + row;
            int newCol = dir[1] + col;
            if (newRow < 0 || newCol < 0 || newRow >= grid.length || newCol >= grid[row].length || grid[newRow][newCol] == '0') {
                continue;
            }
            dfs(newRow, newCol, grid);
        } 
    }
}
