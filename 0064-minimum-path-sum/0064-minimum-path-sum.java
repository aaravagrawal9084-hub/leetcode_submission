class Solution {
    public int minPathSum(int[][] grid) {
        int[][] dp = new int[202][202];
        for(int i = 0;i<dp.length;i++){
            for(int j = 0;j<dp[0].length;j++){
                dp[i][j] = -1;
            }
        }
        int m = grid.length;
        int n = grid[0].length;
        return sum(grid, m, n, 0, 0,dp);
    }

    public static int sum(int[][] grid, int m, int n,int row, int col,int[][] dp) {
        if (row >= m || col >= n) {
            return Integer.MAX_VALUE;
        }
        if (row == m - 1 && col == n - 1) {
            return grid[row][col];
        }
        if(dp[row][col]!=-1){
            return dp[row][col];
        }
        int down = sum(grid, m, n, row + 1, col,dp);
        int right = sum(grid, m, n, row, col + 1,dp);
        return dp[row][col] = grid[row][col] + Math.min(down,right);
    }
}