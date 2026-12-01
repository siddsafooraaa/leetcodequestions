class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
           adj.add(new ArrayList<>());
             }

            for (int i = 0; i < prerequisites.length; i++) {
             int a = prerequisites[i][0];
            int b = prerequisites[i][1];

             adj.get(b).add(a);
            }
        if(isCyclic(adj)){
            return false;
        }
        return true;
    }
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj){
        int V=adj.size();
        int[] path=new int[V];
        int[] visited=new int[V];
        for(int i=0;i<V;i++){
            if(path[i]==0){
                if(dfs(i,adj,path,visited)==true){
                    return true;
            }
        }
    }
    return false;
    }
    public boolean dfs(int node,ArrayList<ArrayList<Integer>> adj,int[] path,int[] visitedpath){
        path[node]=1;
        visitedpath[node]=1;
        for(int i:adj.get(node)){
            if(path[i]==0){
                if(dfs(i,adj,path,visitedpath)==true){
                    return true;
                }
            }else if(visitedpath[i]==1){
                return true;
            }
        }
        visitedpath[node]=0;
            return false;
    }
}