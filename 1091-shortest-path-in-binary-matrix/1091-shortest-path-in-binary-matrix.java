class Pair{
    int distance;
    int row,col;
    public Pair(int distance,int row,int col){
        this.distance=distance;
        this.row=row;
        this.col=col;
    }
}

class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n=grid.length;
        if(grid[0][0]==1 || grid[n-1][n-1]==1) return -1;
        if(grid.length==1 && grid[0][0]==0) return 1;
        Queue<Pair>q=new LinkedList<>();
        int[]di={-1,-1,-1,0,0,1,1,1};
        int[]dj={-1,0,1,-1,1,-1,0,1};
        int [][]distArray=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                distArray[i][j]=Integer.MAX_VALUE;
            }
        }
        distArray[0][0]=1;
        q.add(new Pair(1,0,0));
        while(!q.isEmpty()){
            int distance=q.peek().distance;
            int row=q.peek().row;
            int col=q.peek().col;
            q.remove();
            for(int i=0;i<8;i++){
                int nRow=row+di[i];
                int nCol=col+dj[i];
                if(nRow>=0 && nRow<n && nCol>=0 && nCol<n && distance+1<distArray[nRow][nCol] && grid[nRow][nCol]==0){
                    distArray[nRow][nCol]=distance+1;
                    if(nRow==n-1 && nCol==n-1) return distance+1;
                    q.add(new Pair(distance+1,nRow,nCol));
                }
            }
        }
        return -1;
    }
}