
class Solution {
    public int countPaths(int n, int[][] roads) {

        int mod = 1000000007;

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : roads) {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            adj.get(u).add(new int[]{v, wt});
            adj.get(v).add(new int[]{u, wt});
        }

        long[] dist = new long[n];
        int[] ways = new int[n];

        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1])
        );

        dist[0] = 0;
        ways[0] = 1;

        pq.add(new long[]{0, 0});

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            int node = (int) curr[0];
            long dis = curr[1];

            if (dis > dist[node]) {
                continue;
            }

            for (int[] it : adj.get(node)) {

                int no = it[0];
                int wt = it[1];

                long newDist = wt + dis;

                if (newDist < dist[no]) {

                    dist[no] = newDist;

                    pq.add(new long[]{no, newDist});

                    ways[no] = ways[node];
                }

                else if (newDist == dist[no]) {

                    ways[no] = (ways[no] + ways[node]) % mod;
                }
            }
        }

        return ways[n - 1];
    }
}
