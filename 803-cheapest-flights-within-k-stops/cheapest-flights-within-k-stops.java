class Pair{
    int first;
    int second;
    public Pair(int first,int second){
        this.first=first;
        this.second=second;
    }
}

class Tuple{
    int stops;
    int node;
    int cost;
    public Tuple(int stops,int node,int cost){
        this.stops=stops;
        this.node=node;
        this.cost=cost;
    }
}

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<Pair>>adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        int m=flights.length;
        for(int i=0;i<m;i++){
            adj.get(flights[i][0]).add(new Pair(flights[i][1],flights[i][2]));
        }
        Queue<Tuple>q=new LinkedList<>();
        q.add(new Tuple(0,src,0));
        int[]disArray=new int[n];
        Arrays.fill(disArray,Integer.MAX_VALUE);
        disArray[src]=0;
        while(!q.isEmpty()){
            int stops=q.peek().stops;
            int node=q.peek().node;
            int cost=q.peek().cost;
            q.remove();
            if(stops>k)continue;
            for(Pair it:adj.get(node)){
                int adjNode=it.first;
                int edgeWeight=it.second;
                if(cost+edgeWeight<disArray[adjNode] && stops<=k){
                    disArray[adjNode]=cost+edgeWeight;
                    q.add(new Tuple(stops+1,adjNode,disArray[adjNode]));
                }
            }
        }
        if(disArray[dst]==Integer.MAX_VALUE) return -1;
        return disArray[dst];
    }
}