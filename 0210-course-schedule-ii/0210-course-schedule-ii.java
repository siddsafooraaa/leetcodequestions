class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < prerequisites.length; i++) {
            int a = prerequisites[i][0];
            int b = prerequisites[i][1];
            adj.get(b).add(a);
        }
        int V = numCourses;
        int[] vis = new int[V];
        int[] pathVis = new int[V];
        Stack<Integer> stack = new Stack<>();
        for(int i = 0; i < V; i++) {
            if(vis[i] == 0) {
                if(dfs(i, vis, pathVis, stack, adj)) {
                    return new int[0];
                }
            }
        }
        int[] ans = new int[V];
        int idx = 0;
        while(!stack.isEmpty()) {
            ans[idx++] = stack.pop();
        }
        return ans;
    }
    static boolean dfs(int node, int[] vis, int[] pathVis, Stack<Integer> stack,ArrayList<ArrayList<Integer>> adj) {
        vis[node] = 1;
        pathVis[node] = 1;
        for(int i : adj.get(node)) {
            if(vis[i] == 0) {
                if(dfs(i, vis, pathVis, stack, adj)) {
                    return true;
                }
            }
            else if(pathVis[i] == 1) {
                return true;
            }
        }
        pathVis[node] = 0;
        stack.push(node);
        return false;
    }
}