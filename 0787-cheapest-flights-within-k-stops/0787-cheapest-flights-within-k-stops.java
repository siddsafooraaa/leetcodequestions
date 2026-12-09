class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] flight : flights) {
            int u = flight[0];
            int v = flight[1];
            int wt = flight[2];

            adj.get(u).add(new int[]{v, wt});
        }
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{0, src, 0});
        dist[src] = 0;
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int stops = curr[0];
            int node = curr[1];
            int cost = curr[2];
            if (stops > k) {
                continue;
            }
            for (int[] it : adj.get(node)) {
                int adjNode = it[0];
                int wt = it[1];
                if (cost + wt < dist[adjNode] && stops <= k) {
                    dist[adjNode] = cost + wt;
                    q.add(new int[]{stops + 1,adjNode,cost + wt });
                }
            }
        }
        if (dist[dst] == Integer.MAX_VALUE) {
            return -1;
        }

        return dist[dst];
    }
}