class Solution {
    int dr[]={-1,1,0,0};
    int dc[]={0,0,-1,1};
    int dfs(int[][] grid,int r,int c){
        if(r<0||c<0||r>=grid.length||c>=grid[0].length||grid[r][c]==0){
            return 0;
        }
        grid[r][c]=0;
        int area=1;
        for(int i=0;i<4;i++){
            area+=dfs(grid,r+dr[i],c+dc[i]);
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