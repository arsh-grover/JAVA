class Solution {
    public boolean dfs(int node,ArrayList<ArrayList<Integer>>adj,boolean[]vis,boolean[]pathVis){
        vis[node]=true;
        pathVis[node]=true;
        for(int it:adj.get(node)){
            if(!vis[it]){
                if(dfs(it,adj,vis,pathVis)==false) return false;
            }
            else if(pathVis[it]) return false;
        }
        pathVis[node]=false;
        return true;
    }
    public boolean canFinish(int V, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int[]pre:prerequisites){
            int a=pre[0];
            int b=pre[1];
            adj.get(b).add(a);
        }
        boolean[]vis=new boolean[V];
        boolean[]pathVis=new boolean[V];
        for(int i=0;i<V;i++){
            if(dfs(i,adj,vis,pathVis)==false) return false;
        }
        return true;
    }
}