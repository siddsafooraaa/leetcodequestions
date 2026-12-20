class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> res=new ArrayList<>();
        ArrayList<Integer> list=new ArrayList<>();
        int n=graph.length;
        dfs(0,n-1,graph,list,res);
        return res; 
    }
    public void dfs(int node,int target,int[][] graph,List<Integer> list,List<List<Integer>> res){
        list.add(node);
        if(node==target){
            res.add(new ArrayList<>(list));
             list.remove(list.size()-1);
            return;
        }
        for(Integer it:graph[node]){
            dfs(it,target,graph,list,res);
        }
        list.remove(list.size()-1);
    }
}