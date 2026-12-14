// class Solution {
//     public static int fxn(int m,int n,int i,int j,int dp[][]){
//         if(i==m-1 && j==n-1) return 1;
//         if(i>=m || j>=n) return 0;
//         if(dp[i][j]!=-1) return dp[i][j];
//         int down=fxn(m,n,i+1,j,dp);
//         int right=fxn(m,n,i,j+1,dp);
//         return dp[i][j]=down+right;
//     }
//     public int uniquePaths(int m, int n) {
//         int dp[][]=new int[m+1][n+1];
//         for(int i=0;i<m;i++){
//             Arrays.fill(dp[i],-1);
//         }
//         return fxn(m,n,0,0,dp);
//     }
// }


// Tabu

class Solution{
    public int uniquePaths(int m,int n){
        int dp[][]=new int[m+1][n+1];
        dp[m-1][n-1]=1;
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                if(i==m-1 && j==n-1) continue;
                int down=dp[i+1][j];
                int right=dp[i][j+1];
                dp[i][j]=down+right;
            }
        }
        return dp[0][0];
    }
}