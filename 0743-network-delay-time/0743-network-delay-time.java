class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<int[]>> adj=new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge:times){
            int u=edge[0];
            int v=edge[1];
            int wt=edge[2];
            adj.get(u).add(new int[]{v,wt});
        }
        int[] dist=new int[n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        dist[k]=0;
        pq.add(new int[]{0,k});
        while(!pq.isEmpty()){
            int[] curr=pq.poll();
            int distance=curr[0];
            int node=curr[1];
            if(distance>dist[node]){
                continue;
            }
            for(int[] neighbour:adj.get(node)){
                int adjNode=neighbour[0];
                int wt=neighbour[1];
                if(distance+wt<dist[adjNode]){
                    dist[adjNode]=distance+wt;
                    pq.add(new int[]{dist[adjNode],adjNode});
                }
            }
    }
        int min = 0;
        for(int i = 1; i <=n; i++) {
            if(dist[i] == Integer.MAX_VALUE) {
                return -1;
            }
            min = Math.max(min, dist[i]);
        }
        return min;
    }
}