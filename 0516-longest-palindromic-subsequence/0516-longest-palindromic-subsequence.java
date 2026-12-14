class Solution {
    public int solve(int left,int right,int n,int[][] dp,String s){
        if(left==right)return 1;
        if(left>right)return 0;
        if(dp[left][right]!=-1)return dp[left][right];
        if(s.charAt(left)==s.charAt(right)){
            return 2+solve(left+1,right-1,n,dp,s);
        }
        int a=solve(left+1,right,n,dp,s);
        int b=solve(left,right-1,n,dp,s);
        return dp[left][right]=Math.max(a,b);
    }
    public int longestPalindromeSubseq(String s) {
        int n=s.length();
        int[][] dp=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=-1;
            }
        }
        return solve(0,n-1,n,dp,s);
    }
}