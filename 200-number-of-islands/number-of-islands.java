
class Pair{
    int first;
    int second;
    public Pair(int first, int second){
        this.first=first;
        this.second=second;
    }
}

class Solution {
    public void bfs(int row,int col,boolean[][]vis,char[][]grid){
        Queue<Pair>q=new LinkedList<Pair>();
        vis[row][col]=true;
        q.add(new Pair(row,col));
        int[]di={-1,1,0,0};
        int[]dj={0,0,-1,1};
        int m=grid.length;
        int n=grid[0].length;
        while(!q.isEmpty()){
            int ro=q.peek().first;
            int co=q.peek().second;
            q.remove();
            for(int i=0;i<4;i++){
                int nRow=ro+di[i];
                int nCol=co+dj[i];
                if(nRow>=0 && nRow<m && nCol>=0 && nCol<n && grid[nRow][nCol]=='1' && vis[nRow][nCol]==false){
                    vis[nRow][nCol]=true;
                    q.add(new Pair(nRow,nCol));
                }
            }
        }
    }
    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int count=0;
        boolean[][]vis=new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(vis[i][j]==false && grid[i][j]=='1'){
                    count++;
                    bfs(i,j,vis,grid);
                }
            }
        }
        return count;
    }
}