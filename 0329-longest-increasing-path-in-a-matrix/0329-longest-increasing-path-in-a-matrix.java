class Solution {
    public static int fxn(int matrix[][],int i,int j,int dp[][]){
        if(dp[i][j]!=-1) return dp[i][j];
        int n=matrix.length,m=matrix[0].length;
        int ans=1;
        int row[]={-1,1,0,0};
        int col[]={0,0,-1,1};
        for(int k=0;k<4;k++){
            int x=i+row[k];
            int y=j+col[k];
            if(x>=0 && x<n && y>=0 && y<m && matrix[x][y]>matrix[i][j]){
                ans=Math.max(ans,1+fxn(matrix,x,y,dp));
            }
        }
        return dp[i][j]=ans;
    }
    public int longestIncreasingPath(int[][] matrix) {
        int n=matrix.length,m=matrix[0].length;
        int dp[][]=new int[n][m];
        for(int i=0;i<n;i++) Arrays.fill(dp[i],-1);
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                ans=Math.max(ans,fxn(matrix,i,j,dp));
            }
        }
        return ans;
    }
}