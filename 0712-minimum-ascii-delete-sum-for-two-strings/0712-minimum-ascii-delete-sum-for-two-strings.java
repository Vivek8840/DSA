class Solution {
    public int minimumDeleteSum(String s1, String s2) {
        int m=s1.length();
        int n=s2.length();
        int dp[][]=new int[m+1][n+1];
        // when s1 is empty;
        for(int i=n-1;i>=0;i--){
            dp[m][i]=dp[m][i+1]+s2.charAt(i);
        }
        // when s2 is empty
        for(int i=m-1;i>=0;i--){
            dp[i][n]=dp[i+1][n]+s1.charAt(i);
        }
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                if(s1.charAt(i)==s2.charAt(j)){
                    dp[i][j]=dp[i+1][j+1];
                }
                else
                {
                   int del1=dp[i+1][j]+s1.charAt(i);
                    int del2=s2.charAt(j)+dp[i][j+1];
                    dp[i][j]=Math.min(del1,del2);
                }
            }
        }
        return dp[0][0];
    }
}