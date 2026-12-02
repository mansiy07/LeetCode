class Solution {
    int dr[]={-1,1,0,0};
    int dc[]={0,0,-1,1};
    public int dfs(int grid[][],int ni,int nj){
        if(ni<0||nj<0||ni>=grid.length||nj>=grid[0].length||grid[ni][nj]==0){
            return 0;
        }
        grid[ni][nj]=0;
        int area=1;
        for(int i=0;i<4;i++){
            area+=dfs(grid,ni+dr[i],nj+dc[i]);
        }
        return area;
    }
    public int maxAreaOfIsland(int[][] grid){
        int maxArea=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    maxArea=Math.max(maxArea,dfs(grid,i,j));
                }
            }
        }
        return maxArea;
    }
}