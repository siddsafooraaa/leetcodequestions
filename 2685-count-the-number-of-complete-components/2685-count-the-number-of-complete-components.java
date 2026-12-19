class Solution {
    int e;
    int v;
    public int countCompleteComponents(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int result=0;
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
        for(int i=0;i<n;i++){
            if(vis[i]==false){
                v=0;
                 e=0;
                dfs(i,vis,adj);
                if(v*(v-1)==e){
                    result++;

                }
            }
        }
        return result;
    }
    public void dfs(int node,boolean[] vis,ArrayList<ArrayList<Integer>> adj){
        vis[node]=true;
      v++;
      e=e+adj.get(node).size();
      for(Integer it:adj.get(node)){
        if(vis[it]==false){
            dfs(it,vis,adj);
        }
      }
    }
}