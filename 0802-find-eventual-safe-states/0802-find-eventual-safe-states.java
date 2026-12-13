class Solution {
    public boolean dfs(int node,boolean[]vis,boolean[]pathVis,boolean[]check,int[][]graph){
        vis[node]=true;
        pathVis[node]=true;
        check[node]=false;
        for(int it:graph[node]){
            if(!vis[it]){
                if(dfs(it,vis,pathVis,check,graph)==true)return true;
            }
            else if(pathVis[it]){
                return true;
            }
        }
        check[node]=true;
        pathVis[node]=false;
        return false;

    }
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int V=graph.length;
        boolean[]vis=new boolean[V];
        boolean[]pathVis=new boolean[V];
        boolean[]check=new boolean[V];
        List<Integer>ans=new ArrayList<>();
        for(int i=0;i<V;i++){
            if(!vis[i]){
                dfs(i,vis,pathVis,check,graph);
            }
        }
        for(int i=0;i<V;i++){
            if(check[i]==true){
                ans.add(i);
            }
        }
        return ans;
    }
}