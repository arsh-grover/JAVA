class Pair{
    long distance;
    int node;
    public Pair(long distance,int node){
        this.distance=distance;
        this.node=node;
    }
}

class Solution {
    public int countPaths(int n, int[][] roads) {
        List<List<Pair>>adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<roads.length;i++){
            int u=roads[i][0];
            int v=roads[i][1];
            long w=roads[i][2];
            adj.get(u).add(new Pair(w,v));
            adj.get(v).add(new Pair(w,u));
        }
        PriorityQueue<Pair>pq=new PriorityQueue<>((a,b)->Long.compare(a.distance,b.distance));
        long[]ways=new long[n];
        long[]disArray=new long[n];
        Arrays.fill(disArray,Long.MAX_VALUE);
        disArray[0]=0;
        ways[0]=1;
        pq.add(new Pair(0,0));
        long mod=(long)(1e9+7);
        while(!pq.isEmpty()){
            long distance=pq.peek().distance;
            int node=pq.peek().node;
            pq.remove();
            if(distance>disArray[node]) continue;
            for(Pair it:adj.get(node)){
                long edgeWeight=it.distance;
                int adjNode=it.node;
                // first time entering with shorter distance
                if(edgeWeight+distance<disArray[adjNode]){
                    disArray[adjNode]=edgeWeight+distance;
                    pq.add(new Pair(disArray[adjNode],adjNode));
                    ways[adjNode]=ways[node];
                }
                else if(edgeWeight+distance==disArray[adjNode]){
                    ways[adjNode]=(ways[adjNode]+ways[node])%mod;
                }

            }
        }
        return (int)(ways[n-1]%mod);
        }
}