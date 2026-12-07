class Solution {
    public int bfs(List<List<Integer>> rooms,boolean[]vis){
        Queue<Integer>q=new LinkedList<>();
        q.add(0);
        vis[0]=true;
        int count=1;
        while(!q.isEmpty()){
            int node=q.poll();
            for(int it:rooms.get(node)){
                if(vis[it]==false){
                    vis[it]=true;
                    count++;
                    q.add(it);
                }
            }
        }
        return count;
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int V=rooms.size();
        boolean[]vis=new boolean[V+1];
       int count= bfs(rooms,vis);
        if(count==V) return true;
        return false;
    }
}