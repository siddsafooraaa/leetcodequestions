class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        ArrayList<ArrayList<int[]>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
         for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
            adj.get(u).add(new int[]{v, wt});
            adj.get(v).add(new int[]{u, wt});
        }
        int ans=-1;
        int mincount=Integer.MAX_VALUE;
        for(int i = 0; i < n; i++) {
            int[] dist = new int[n];
            Arrays.fill(dist, Integer.MAX_VALUE);
            PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
            dist[i] = 0;
            pq.add(new int[]{0, i});
            while(!pq.isEmpty()) {
                int[] curr = pq.poll();
                int distance = curr[0];
                int node = curr[1];
                if(distance > dist[node]) {
                    continue;
                }
                for(int[] neighbor : adj.get(node)) {
                    int adjNode = neighbor[0];
                    int wt = neighbor[1];
                    if(distance + wt < dist[adjNode]) {
                        dist[adjNode] = distance + wt;
                        pq.add(new int[]{dist[adjNode], adjNode});
                    }
                }
            }
            int count=0;
            for(int j=0;j<n;j++){
                if(j!=i && dist[j]<=distanceThreshold){
                    count++;
                }
            }
          if(count<=mincount){
            mincount=count;
            ans=i;
          }

        }
        return ans;
    }
}