class Solution {
    public int getMaximumGold(int[][] grid) {
        int maxGold = 0;

        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] != 0) {
                    maxGold = Math.max(maxGold, backtrack(grid, i, j));
                }
            }
        }
        return maxGold;
    }

    public int backtrack(int[][] grid, int row, int col) {
        if(row < 0 || col < 0 || row >= grid.length || col >= grid[0].length || grid[row][col] == 0) {
            return 0;
        }

        int gold = grid[row][col];
        grid[row][col] = 0;

        int up = backtrack(grid, row - 1, col);
        int down = backtrack(grid, row + 1, col);
        int left = backtrack(grid, row, col - 1);
        int right = backtrack(grid, row, col + 1);

        grid[row][col] = gold;

        return gold + Math.max(Math.max(up, down), Math.max(left, right));
    }
}