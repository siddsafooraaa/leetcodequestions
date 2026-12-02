class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int V=graph.length;
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < V; i++) {
            for(int j : graph[i]) {
                 adj.get(i).add(j);
        }
      }
      int[] vis=new int[V];
      int[] pathvis=new int[V];
      int[] check=new int[V];
      for(int i=0;i<V;i++){
        if(vis[i]==0){
            dfs(i,vis,pathvis,check,adj);
        }
      }
      ArrayList<Integer> list=new ArrayList<>();
      for(int i=0;i<V;i++){
        if(check[i]==1)
        list.add(i);
      }
      return list;
    }
    public boolean dfs(int node,int[] vis,int[] pathvis,int[] check,ArrayList<ArrayList<Integer>> adj){
        vis[node]=1;
        pathvis[node]=1;
        check[node]=0;
        for(int it:adj.get(node)){
            if(vis[it]==0){
                if(dfs(it,vis,pathvis,check,adj)==true){
                    return true;
                }
            }else if(pathvis[it]==1){
                return true;
            }
        }
        pathvis[node]=0;
        check[node]=1;
        return false;
    }
}