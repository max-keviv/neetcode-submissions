class Solution {
    public boolean solve(int i, int j, String s, String p, int[][] dp)
    {

        if(i == s.length() && j == p.length()) return true;
        if(( j >= p.length()) || (i < 0 || j < 0)) return false;
        if(dp[i][j] != 0) return dp[i][j] == 1 ? true : false;
        boolean dotPatternMatching = i < s.length() && p.charAt(j) == '.' ? solve(i+1,j+1,s,p,dp) : false;
        boolean asteriskPatternMatching = p.charAt(j) == '*' ? solve(i,j-1,s,p,dp) || solve(i,j+1,s,p,dp) : false;
        boolean skipAsteriskPatternMatching = p.charAt(j) == '*' ? solve(i,j+1,s,p,dp) : false;
        boolean charMatching = i < s.length() && s.charAt(i) == p.charAt(j) ? solve(i+1,j+1,s,p,dp) : false;
        boolean skip = j < p.length() - 1 && p.charAt(j+1) == '*' ? solve(i,j+2,s,p,dp) : false;
        dp[i][j] = dotPatternMatching || asteriskPatternMatching || skipAsteriskPatternMatching || charMatching || skip ? 1 : -1;
        return dotPatternMatching || asteriskPatternMatching  || charMatching || skip;
    }
    public boolean isMatch(String s, String p) {
        int n = s.length(), m = p.length();
        int dp[][] = new int[s.length()+1][p.length()+1];
        return solve(0,0,s,p,dp);
        
    }
}

// cases
// . *
// c *  - c can be zero as well 
// c .
// 