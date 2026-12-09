class Solution {
    static int dp[][];
    public static int fxn(int i,int coins[],int amount,int dp[][]){
        if(amount==0) return 0;
        if(i==coins.length) return 1000000;
        if(dp[i][amount]!=-1) return dp[i][amount];
        int notTake=fxn(i+1,coins,amount,dp);
        int take=1000000;
        if(coins[i]<=amount){
            take=1+fxn(i,coins,amount-coins[i],dp);
        }
        return dp[i][amount]=Math.min(take,notTake);
    }
    public int coinChange(int[] coins, int amount) {
        dp=new int[coins.length][amount+1];
        for(int i=0;i<coins.length;i++){
            Arrays.fill(dp[i],-1);
        }
        int ans=fxn(0,coins,amount,dp);
        return ans>=1000000?-1:ans;
    }
}
