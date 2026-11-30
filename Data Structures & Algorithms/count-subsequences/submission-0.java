class Solution {
    public int solve(int i, int j, String s, String t, int[][] dp){
        if(j >= t.length()) return 1;
        if(i >= s.length()) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        int pick = s.charAt(i) == t.charAt(j) ? solve(i+1,j+1,s,t,dp) : 0;
        int notPick = solve(i+1,j,s,t,dp);
        dp[i][j] = pick + notPick;
        return dp[i][j];
    }
    public int numDistinct(String s, String t) {
        int n = s.length(), m = t.length();
        int dp[][] = new int[n][m];
        for(int i=0;i<n;i++) Arrays.fill(dp[i],-1);
        return solve(0,0,s,t,dp);
    }
}
