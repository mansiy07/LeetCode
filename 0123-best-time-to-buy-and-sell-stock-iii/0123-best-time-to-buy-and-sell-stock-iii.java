// class Solution {
//     int fxn(int idx,int buy,int cap,int[] prices) {
//         if(idx==prices.length || cap==0) return 0;
//         if(buy==1) {
//             return Math.max(-prices[idx]+fxn(idx+1,0,cap,prices),
//                             fxn(idx+1,1,cap,prices));
//         }
//         return Math.max(prices[idx]+fxn(idx+1,1,cap-1,prices),
//                         fxn(idx+1,0,cap,prices));
//     }
//     public int maxProfit(int[] prices) {
//         return fxn(0,1,2,prices);
//     }
// }


// Memo


// class Solution {
//     int[][][] dp;
//     int fxn(int idx,int buy,int cap,int[] prices) {
//         if(idx==prices.length || cap==0) return 0;
//         if(dp[idx][buy][cap]!=-1) return dp[idx][buy][cap];
//         if(buy==1) {
//             return dp[idx][buy][cap]=Math.max(-prices[idx]+fxn(idx+1,0,cap,prices),
//                                                fxn(idx+1,1,cap,prices));
//         }
//         return dp[idx][buy][cap]=Math.max(prices[idx]+fxn(idx+1,1,cap-1,prices),
//                                            fxn(idx+1,0,cap,prices));
//     }
//     public int maxProfit(int[] prices) {
//         int n=prices.length;
//         dp=new int[n][2][3];
//         for(int i=0;i<n;i++)
//             for(int j=0;j<2;j++)
//                 for(int k=0;k<3;k++)
//                     dp[i][j][k]=-1;
//         return fxn(0,1,2,prices);
//     }
// }


// Tabu


class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int[][][] dp=new int[n+1][2][3];
        for(int idx=n-1;idx>=0;idx--) {
            for(int buy=0;buy<=1;buy++) {
                for(int cap=1;cap<=2;cap++) {
                    if(buy==1) {
                        dp[idx][buy][cap]=Math.max(-prices[idx]+dp[idx+1][0][cap],
                                                   dp[idx+1][1][cap]);
                    }
                    else {
                        dp[idx][buy][cap]=Math.max(prices[idx]+dp[idx+1][1][cap-1],
                                                   dp[idx+1][0][cap]);
                    }
                }
            }
        }
        return dp[0][1][2];
    }
}
