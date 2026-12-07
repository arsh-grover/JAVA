class Pair{
    int first;
    int second;
    public Pair(int first,int second){
        this.first=first;
        this.second=second;
    }
}
class Solution {
    public int bfs(int ro,int co,int[][]grid,boolean[][]vis){
        Queue<Pair>q=new LinkedList<Pair>();
        q.add(new Pair(ro,co));
        vis[ro][co]=true;
        int[]di={-1,1,0,0};
        int[]dj={0,0,-1,1};
        int count=1;
        int m=grid.length;
        int n=grid[0].length;
        while(!q.isEmpty()){
            int row=q.peek().first;
            int col=q.peek().second;
            q.remove();
            for(int i=0;i<4;i++){
                int nRow=row+di[i];
                int nCol=col+dj[i];
                if(nRow>=0 && nRow<m && nCol>=0 && nCol<n && grid[nRow][nCol]==1 && vis[nRow][nCol]==false){
                    count+=1;
                    vis[nRow][nCol]=true;
                    q.add(new Pair(nRow,nCol));
                }
            }
        }
        return count;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int maxi=0;
        boolean[][]vis=new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(vis[i][j]==false && grid[i][j]==1)
                maxi=Math.max(maxi,bfs(i,j,grid,vis));
            }
        }
        return maxi;
    }
}