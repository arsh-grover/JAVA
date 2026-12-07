class Solution {
    public void bfs(int start,int[][]isConnected,boolean[]vis){
        Queue<Integer>q=new LinkedList<>();
        vis[start]=true;
        q.add(start);
       while(!q.isEmpty()){
        int curr=q.poll();
        for(int j=0;j<isConnected.length;j++){
            if(isConnected[curr][j]==1 && vis[j]==false){
                vis[j]=true;
                q.add(j);
            }
        }
       }
    }
    public int findCircleNum(int[][] isConnected) {
        int count=0;
        int V=isConnected.length;
        boolean[]vis=new boolean[V];
        for(int i=0;i<V;i++){
            if(vis[i]==false){
                count++;
                bfs(i,isConnected,vis);
            }
        }
        return count;
    }
}