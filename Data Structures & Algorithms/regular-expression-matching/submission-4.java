class Solution {
    public boolean solve(int i, int j, String s, String p, int[][] dp)
    {
        int n = s.length(), m = p.length();
        if(j == p.length()) return i == n;
        if(dp[i][j] != -1) return dp[i][j] == 1 ? true : false;
        boolean match = i < n && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.') ? true : false;
        boolean ans = false;
        if(j+1 < m && p.charAt(j+1) == '*')
        {
            ans = (match && solve(i+1,j,s,p,dp)) || solve(i,j+2,s,p,dp);
        }
        else{
            ans = match && solve(i+1,j+1,s,p,dp);
        }
        dp[i][j] = ans ? 1 : -1;
        return ans;
    }
    public boolean isMatch(String s, String p) {
        int n = s.length(), m = p.length();
        // int dp[][] = new int[s.length()+1][p.length()+1];
        // for(int i=0;i<=n;i++) Arrays.fill(dp[i],-1);
        // return solve(0,0,s,p,dp);
        boolean dp[][] = new boolean[n+1][m+1];
        dp[n][m] = true;
        for(int i=0;i<n;i++) dp[i][m]=false;
        for(int i=n;i>=0;i--)
        {
            for(int j=m-1;j>=0;j--)
            {
                boolean match = i < n && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.') ? true : false;
                boolean ans = false;
                if(j+1 < m && p.charAt(j+1) == '*')
                {
                    ans = (match && dp[i+1][j]) || dp[i][j+2];
                }
                else{
                    ans = match && dp[i+1][j+1];
                }
                dp[i][j] = ans;
                
            }
        }
        return dp[0][0];
    }
}

// cases
// . *
// c *  - c can be zero as well 
// c .
// 