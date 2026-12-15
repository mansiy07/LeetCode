class Solution {
    public static int fxn(int obstacleGrid[][],int i,int j,int dp[][]){
        int n=obstacleGrid.length,m=obstacleGrid[0].length;
        if(i>=n || j>=m) return 0;
        if(obstacleGrid[i][j]==1) return 0;
        if(i==n-1 && j==m-1) return 1;
        if(dp[i][j]!=-1) return dp[i][j];
        int down=fxn(obstacleGrid,i+1,j,dp);
        int right=fxn(obstacleGrid,i,j+1,dp);
        return dp[i][j]=down+right;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n=obstacleGrid.length,m=obstacleGrid[0].length;
        int dp[][]=new int[n][m];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return fxn(obstacleGrid,0,0,dp);
    }
}


