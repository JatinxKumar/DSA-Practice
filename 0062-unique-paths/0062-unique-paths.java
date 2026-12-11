class Solution {
    public int solve(int m,int n,int [][]dp){
        if(m==1 && n==1)return 1;
        if(m==0 || n==0)return 0;
        if(dp[m][n]!=-1)return dp[m][n];
        int rightWays = solve(m,n-1,dp);
        int leftWays = solve(m-1,n,dp);
        return dp[m][n]=rightWays+leftWays;
    }
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m+1][n+1];
        for(int i=0;i<=m;i++){
            for(int j=0;j<=n;j++){
                dp[i][j]=-1;
            }
        }
        return solve(m,n,dp);
    }
}