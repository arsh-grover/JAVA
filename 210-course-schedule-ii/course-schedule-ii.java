class Solution {
    public void reverse(int[]arr){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
    int i=0;
    public boolean dfs(int node,ArrayList<ArrayList<Integer>>adj,boolean[]vis,boolean[]pathVis,int[]ans){
        vis[node]=true;
        pathVis[node]=true;
        for(int it:adj.get(node)){
            if(!vis[it]){
                if(dfs(it,adj,vis,pathVis,ans)==false) return false;
            }
            else if(pathVis[it]) return false;
        }
        ans[i++]=node;
        pathVis[node]=false;
        return true;
    }
    public int[] findOrder(int V, int[][] prerequisites) {
        i=0;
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
        int[]ans=new int[V];
        for(int i=0;i<V;i++){
            if(!vis[i]){
            if(dfs(i,adj,vis,pathVis,ans)==false) return new int[0];
            }
        }
        reverse(ans);
        return ans;
    }
}