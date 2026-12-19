class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] vis=new boolean[n];
        return dfs(source,destination,vis,adj);
        }
    public boolean dfs(int node,int destination,boolean[] vis,ArrayList<ArrayList<Integer>> adj){
        vis[node]=true;

        if(node==destination){
            return true;
        }
        for(Integer it:adj.get(node)){
            if(vis[it]==false){
                if(dfs(it,destination,vis,adj)){
                    return true;
                }
            }
        }
        return false;
    }
}