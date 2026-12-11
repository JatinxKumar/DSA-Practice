class Solution {
    public int solve(int[][] grid,int[][] dp,int m,int n){
        if(m==0 && n==0)return grid[0][0];
        if(m<0 || n<0)return Integer.MAX_VALUE;
        if(dp[m][n]!=-1)return dp[m][n];
        int left = solve(grid,dp,m,n-1);
        int right=solve(grid,dp,m-1,n);
        return dp[m][n]=grid[m][n]+Math.min(left,right);
    }
    public int minPathSum(int[][] grid) {
        int[][] dp = new int[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                dp[i][j]=-1;
            }
        }
        return solve(grid,dp,grid.length-1,grid[0].length-1);
    }
}