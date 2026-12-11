class Solution {
    public boolean bfs(int start,int[][] graphs,int[]colour){
        Queue<Integer>q=new LinkedList<>();
        q.add(start);
        colour[start]=0;
        while(!q.isEmpty()){
            int node=q.peek();
            q.remove();
            for(int it:graphs[node]){
                if(colour[it]==-1){
                    colour[it]=1-colour[node];
                    q.add(it);
                }
                else if(colour[it]==colour[node]) return false;
            }
        }
        return true;
    }
    public boolean isBipartite(int[][] graphs) {
        int V=graphs.length;
        // colour matrix
        int[]colour=new int[V];
        Arrays.fill(colour,-1);
        for(int i=0;i<V;i++){
            if(colour[i]==-1){
                if(bfs(i,graphs,colour)==false) return false;
            }
        }
        return true;
    }
}