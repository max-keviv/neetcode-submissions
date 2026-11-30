class Solution {
    public int solve(int i, int j, String word1, String word2, int[][] dp){
        int n = word1.length(), m = word2.length();
        if(i == n && j == m) return 0;
        if(i == n){
            return Math.abs(m-j);
        }
        if(j == word2.length()){
            return Math.abs(n-i);
        }
        if(dp[i][j] != -1) return dp[i][j];
        int noOperation = word1.charAt(i) == word2.charAt(j) ? solve(i+1,j+1,word1,word2,dp) : 0;
        int replace = word1.charAt(i) != word2.charAt(j) ? 1 + solve(i+1,j+1,word1,word2,dp) : noOperation;
        int delete = word1.charAt(i) != word2.charAt(j) ? 1 + solve(i+1,j,word1,word2,dp) : noOperation;
        int insert = word1.charAt(i) != word2.charAt(j) ? 1 + solve(i,j+1,word1,word2,dp) : noOperation;
        dp[i][j] = Math.min(insert,Math.min(replace,delete));
        return dp[i][j];
    }
    public int minDistance(String word1, String word2) {
        int n = word1.length(), m = word2.length();
        int dp[][] = new int[n+1][m+1];
        // for(int i=0;i<=n;i++) Arrays.fill(dp[i],-1);
        // return solve(0,0,word1,word2,dp);
        for(int i=n;i>=0;i--)
        {
            for(int j=m;j>=0;j--)
            {
                if(i == n || j == m)
                {
                    if(i == n){
                        dp[i][j] = Math.abs(m-j);
                    }
                    if(j == m){
                        dp[i][j] = Math.abs(n-i);
                    }
                    continue;
                }
                int noOperation = word1.charAt(i) == word2.charAt(j) ? solve(i+1,j+1,word1,word2,dp) : 0;
                int replace = word1.charAt(i) != word2.charAt(j) ? 1 + solve(i+1,j+1,word1,word2,dp) : noOperation;
                int delete = word1.charAt(i) != word2.charAt(j) ? 1 + solve(i+1,j,word1,word2,dp) : noOperation;
                int insert = word1.charAt(i) != word2.charAt(j) ? 1 + solve(i,j+1,word1,word2,dp) : noOperation;
                dp[i][j] = Math.min(insert,Math.min(replace,delete));
            }
        }
        return dp[0][0];
    }
}

// monkeys
// money

// index 3 - 1 + 1 + 2
// index 3 - 1 + 2 + 