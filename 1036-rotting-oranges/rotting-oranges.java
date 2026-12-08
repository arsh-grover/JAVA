class Pair{
    int first;
    int second;
    int third;
    public Pair(int first,int second,int third){
        this.first=first;
        this.second=second;
        this.third=third;
    }
}

class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<Pair>q=new LinkedList<>();
        int m=grid.length;
        int n=grid[0].length;
        int[][]vis=new int[m][n];
        int[]di={-1,1,0,0};
        int[]dj={0,0,-1,1};
        int countFresh=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1) countFresh++;
                if(grid[i][j]==2){
                    q.add(new Pair(i,j,0));
                    vis[i][j]=2;
                }
                else vis[i][j]=0;
            }
        }
        int mini=0;
        int countFresh2=0;
        while(!q.isEmpty()){
            int ro=q.peek().first;
            int co=q.peek().second;
            int t=q.peek().third;
            q.remove();
            mini=Math.max(mini,t);
            for(int i=0;i<4;i++){
                int nRow=ro+di[i];
                int nCol=co+dj[i];
                if(nRow>=0 && nRow<m && nCol>=0 && nCol<n && grid[nRow][nCol]==1 && vis[nRow][nCol]==0){
                    q.add(new Pair(nRow,nCol,t+1));
                    vis[nRow][nCol]=2;
                    countFresh2++;
                }
            }
        }
        if(countFresh!=countFresh2) return -1;
        return mini;
    }
}