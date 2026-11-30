class Solution {
    public int solve(int i, int j, String s, String t, int[][] dp){
        if(j == 0) return 1;
        if(i == 0) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        int pick = s.charAt(i-1) == t.charAt(j-1) ? solve(i-1,j-1,s,t,dp) : 0;
        int notPick = solve(i-1,j,s,t,dp);
        dp[i][j] = pick + notPick;
        return dp[i][j];
    }
    public int numDistinct(String s, String t) {
        int n = s.length(), m = t.length();
        int dp[][] = new int[n+1][m+1];
        // for(int i=0;i<=n;i++) Arrays.fill(dp[i],-1);
        // return solve(n,m,s,t,dp);

        for(int i=1;i<=n;i++)
        {
            dp[i-1][0] = 1;
            for(int j=1;j<=m;j++){
                int pick = s.charAt(i-1) == t.charAt(j-1) ? dp[i-1][j-1] : 0;
                int notPick = dp[i-1][j];
                dp[i][j] = pick + notPick;
            }
        }
        return dp[n][m];
    }
}
