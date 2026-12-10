class Solution {
    public static int fxn(int n,int dp[]){
        if(n==0) return 0;
        if(n==1 || n==2) return 1;
        if(dp[n]!=-1) return dp[n];
        return dp[n]=fxn(n-1,dp)+fxn(n-2,dp)+fxn(n-3,dp);
    }
    public int tribonacci(int n) {
        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);
        return fxn(n,dp);
    }
}