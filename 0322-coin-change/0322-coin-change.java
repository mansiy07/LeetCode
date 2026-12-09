// class Solution {
//     static int dp[][];
//     public static int fxn(int i,int coins[],int amount,int dp[][]){
//         if(amount==0) return 0;
//         if(i==coins.length) return 1000000;
//         if(dp[i][amount]!=-1) return dp[i][amount];
//         int notTake=fxn(i+1,coins,amount,dp);
//         int take=1000000;
//         if(coins[i]<=amount){
//             take=1+fxn(i,coins,amount-coins[i],dp);
//         }
//         return dp[i][amount]=Math.min(take,notTake);
//     }
//     public int coinChange(int[] coins, int amount) {
//         dp=new int[coins.length][amount+1];
//         for(int i=0;i<coins.length;i++){
//             Arrays.fill(dp[i],-1);
//         }
//         int ans=fxn(0,coins,amount,dp);
//         return ans>=1000000?-1:ans;
//     }
// }


// Tabu


class Solution {
    public int coinChange(int coins[],int amount) {
        int n=coins.length;
        int dp[][]=new int[n+1][amount+1];
        for(int i=0;i<=n;i++) {
            for(int j=1;j<=amount;j++) {
                dp[i][j]=1000000;
            }
        }
        for(int i=n-1;i>=0;i--) {
            for(int j=1;j<=amount;j++) {
                int notTake=dp[i+1][j];
                int take=1000000;
                if(coins[i]<=j) {
                    take=1+dp[i][j-coins[i]];
                }
                dp[i][j]=Math.min(take,notTake);
            }
        }
        return dp[0][amount]>=1000000?-1:dp[0][amount];
    }
}
