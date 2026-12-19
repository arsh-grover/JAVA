class Pair{
    int effort;
    int row;
    int col;
    public Pair(int effort,int row, int col){
        this.effort=effort;
        this.row=row;
        this.col=col;
    }
}

class Solution {
    public int minimumEffortPath(int[][] heights) {
        int n=heights.length;
        int m=heights[0].length;
        int[][]distArray=new int[n][m];
        PriorityQueue<Pair>pq=new PriorityQueue<>((a,b)->a.effort-b.effort);
        int currEffort=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                distArray[i][j]=Integer.MAX_VALUE;
            }
        }
        distArray[0][0]=0;
        int[]di={-1,1,0,0};
        int[]dj={0,0,-1,1};
        pq.add(new Pair(0,0,0));
        while(!pq.isEmpty()){
            int effort=pq.peek().effort;
            int row=pq.peek().row;
            int col=pq.peek().col;
            pq.remove();
            if(effort>distArray[row][col]) continue;
            if(row==n-1 && col==m-1) return effort;
            for(int i=0;i<4;i++){
                int nRow=row+di[i];
                int nCol=col+dj[i];
                if(nRow>=0 && nRow<n && nCol>=0 && nCol<m){
                    int diff=Math.abs(heights[row][col]-heights[nRow][nCol]);
                    int newEffort=Math.max(effort,diff);
                    if(newEffort<distArray[nRow][nCol]){
                        distArray[nRow][nCol]=newEffort;
                        pq.add(new Pair(newEffort,nRow,nCol));
                    }
                }
            }
        }
        return -1;
    }
}