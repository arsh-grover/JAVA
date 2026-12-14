class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer>ans=new ArrayList<>();
        List<List<Integer>>adjRev=new ArrayList<>();
        int V=graph.length;
        for(int i=0;i<V;i++){
            adjRev.add(new ArrayList<>());
        }
        int[]outdegree=new int[V];
        for(int i=0;i<V;i++){
            for(int it:graph[i]){
                adjRev.get(it).add(i);
                outdegree[i]++;
            }
        }
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<V;i++){
            if(outdegree[i]==0) q.add(i);
        }
        while(!q.isEmpty()){
            int node=q.poll();
            ans.add(node);
            for(int it:adjRev.get(node)){
                outdegree[it]--;
                if(outdegree[it]==0)q.add(it);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}