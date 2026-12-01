class Solution {
    int dr[]={-1,1,0,0};
    int dc[]={0,0,-1,1};
    void dfs(int[][] image,int r,int c,int oldColor,int newColor){
        image[r][c]=newColor;
        for(int i=0;i<4;i++){
            int nr=r+dr[i];
            int nc=c+dc[i];
            if(nr>=0 && nr<image.length && nc>=0 && nc<image[0].length && image[nr][nc]==oldColor){
                dfs(image,nr,nc,oldColor,newColor);
            }
        }
    }
    public int[][] floodFill(int[][] image,int sr,int sc,int color){
        int oldColor=image[sr][sc];
        if(oldColor==color){
            return image;
        }
        dfs(image,sr,sc,oldColor,color);
        return image;
    }
}
