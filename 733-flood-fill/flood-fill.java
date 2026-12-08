class Solution {
    public void dfs(int[][] image,int row,int col,int iniColor,int newColor,int[][]ans){
        int[]di={-1,1,0,0};
        int[]dj={0,0,-1,1};
        int m=image.length;
        int n=image[0].length;
        ans[row][col]=newColor;
        for(int i=0;i<4;i++){
            int nRow=row+di[i];
            int nCol=col+dj[i];
            if(nRow>=0 && nRow<m && nCol>=0 && nCol<n && image[nRow][nCol]==iniColor && ans[nRow][nCol]!=newColor){
                dfs(image,nRow,nCol,iniColor,newColor,ans);
            }
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int[][]ans=image;
        int iniColor=image[sr][sc];
        dfs(image,sr,sc,iniColor,color,ans);
        return ans;
    }
}