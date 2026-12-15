class Solution {
    public int uniquePathsIII(int[][] grid) {
        int row = 0, col = 0;
        int count = 0;

        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] != -1) {
                    count++;
                }
                if(grid[i][j] == 1) {
                    row = i;
                    col = j;
                } 
            }
        }
        return dfs(grid, row, col, count);
    }

    public int dfs(int[][] grid, int row, int col, int count) {
        if(row < 0 || col < 0 || row >= grid.length || col >= grid[0].length || grid[row][col] == -1) {
            return 0;
        }

        if(grid[row][col] == 2) {
            return count == 1 ? 1 : 0;
        }

        int temp = grid[row][col];
        grid[row][col] = -1;

        int paths = dfs(grid, row + 1, col, count - 1) +
                    dfs(grid, row - 1, col, count - 1) +
                    dfs(grid, row, col + 1, count - 1) +
                    dfs(grid, row, col - 1, count - 1);

        grid[row][col] = temp;
        return paths;
    }
}