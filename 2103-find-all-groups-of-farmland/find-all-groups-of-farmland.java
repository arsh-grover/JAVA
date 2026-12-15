class Pair {
    int first;
    int second;

    public Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        int[] di = { -1, 1, 0, 0 };
        int[] dj = { 0, 0, -1, 1 };
        boolean[][] vis = new boolean[m][n];
        ArrayList<int[]>ans=new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 && !vis[i][j]) {
                    int minRow=i;
                    int minCol=j;
                    int maxRow=i;
                    int maxCol=j;
                    Queue<Pair> q = new LinkedList<>();
                    q.add(new Pair(i, j));
                    vis[i][j] = true;
                    while (!q.isEmpty()) {
                        int row = q.peek().first;
                        int col = q.peek().second;
                        q.remove();
                        for(int k=0;k<4;k++){
                            int nRow=row+di[k];
                            int nCol=col+dj[k];
                            if(nRow>=0 && nRow<m && nCol>=0 && nCol<n && land[nRow][nCol]==1 && !vis[nRow][nCol]){
                                maxRow=Math.max(maxRow,nRow);
                                maxCol=Math.max(maxCol,nCol);
                                q.add(new Pair(nRow,nCol));
                                vis[nRow][nCol]=true;
                            }
                        }
                        
                    }
                    ans.add(new int[]{minRow,minCol,maxRow,maxCol});
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}