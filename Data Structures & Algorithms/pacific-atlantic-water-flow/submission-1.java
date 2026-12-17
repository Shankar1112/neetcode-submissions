class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length, cols = heights[0].length;
        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];        

        for (int i = 0; i < rows; i++) {
            dfs(pacific, i, 0, heights);
            dfs(atlantic, i, cols - 1, heights);
        }

        for (int i = 0; i < cols; i++) {
            dfs(pacific, 0, i, heights);
            dfs(atlantic, rows - 1, i, heights);
        }

        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    res.add(Arrays.asList(i, j));
                }
            }
        }
        return res;
        
    }

    void dfs(boolean[][] res, int row, int col, int[][] heights) {
        res[row][col] = true;
        int[][] dirs = new int[][] {
            {-1, 0},
            {1, 0},
            {0, 1},
            {0, -1}
        };

        for (int[] dir : dirs) {
            int newRow = row + dir[0];
            int newCol = col + dir[1];

            if (newRow < 0 || newCol < 0 || newRow >= heights.length || newCol >= heights[0].length || heights[newRow][newCol] < heights[row][col] || res[newRow][newCol]) {
                continue;
            }
            dfs(res, newRow, newCol, heights);
        }
    }
}
