class Solution {
    public boolean isBipartite(int[][] graph) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int V=graph.length;
        for(int i=0;i<graph.length;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<V;i++){
            for(int j:graph[i]){
                adj.get(i).add(j);
            }
        }
         int[] colour = new int[V];
        Arrays.fill(colour, -1);
        for (int i = 0; i < V; i++) {
            if (colour[i] == -1) {
                if (!check(i, colour, adj,V)) {
                    return false;
                }
            }
        }
        return true;
    }
    public boolean check(int node,int[] colour,ArrayList<ArrayList<Integer>> adj,int V){
        colour[node]=0;
        Queue<Integer> q=new LinkedList<>();
        q.add(node);
        while(!q.isEmpty()){
            int curr=q.poll();
        for(Integer i:adj.get(curr)){
            if(colour[i]==-1){
                colour[i]=1-colour[curr];
                q.add(i);
            }else if(colour[i]==colour[curr]){
                return false;
            }
        }
        }
        return true;
    }
}