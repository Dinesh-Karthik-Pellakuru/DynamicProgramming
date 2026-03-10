//https://leetcode.com/submissions/detail/1941699033/
class EditDistanceSolution {
    public int minDistance(String word1, String word2) {
        int n=word1.length();
        int m=word2.length();
        int[][] dp=new int[n+1][m+1];
        for(int i=1;i<=n;i++)
            dp[i][0]=i;
        for(int i=1;i<=m;i++)
            dp[0][i]=i;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(word1.charAt(i-1)==word2.charAt(j-1))
                     dp[i][j]=dp[i-1][j-1];
                else
                    dp[i][j]=1+Math.min(dp[i][j-1],Math.min(dp[i-1][j],dp[i-1][j-1]));
            }
        }
        return dp[n][m];
    }
    public static void main(String[] args) {
        EditDistanceSolution solution = new EditDistanceSolution();
        String word1 = "kitten";
        String word2 = "sitting";
        int result = solution.minDistance(word1, word2);
        System.out.println("Minimum edit distance: " + result);
    }
}