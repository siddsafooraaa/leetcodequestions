class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        Subsets(0,nums,new ArrayList<>(),ans);
        return ans;
        
    }
    static void Subsets(int index, int[] arr,List<Integer> list,List<List<Integer>> ans) {
        if(index==arr.length){
            ans.add(new ArrayList(list));
            return;
        }
        list.add(arr[index]);
        Subsets(index+1,arr,list,ans);
        list.remove(list.size()-1);
        Subsets(index+1,arr,list,ans);
}
}