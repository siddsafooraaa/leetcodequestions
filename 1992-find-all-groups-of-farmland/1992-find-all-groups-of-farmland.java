class Solution {
    int r2;
    int c2;
    int m;
    int n;
    int[][] directions={
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1}
       };
    public int[][] findFarmland(int[][] land) {
        ArrayList<int[]> res=new ArrayList<>();
        m=land.length;
        n=land[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1) {
                    int r1=i;
                    int c1=j;
                    r2=-1;
                    c2=-1;
                    dfs(land,i,j);
                    res.add(new int[]{r1,c1,r2,c2});
                }           }
        }
        return res.toArray(new int[res.size()][]);
    }
    public void dfs(int[][] land,int i,int j){

       land[i][j]=0;
       r2 = Math.max(r2, i);
        c2 = Math.max(c2, j);
       for(int[] dir:directions){
        int i_=i+dir[0];
        int j_=j+dir[1];

        if(i_>=0 && i_<m && j_>=0 && j_<n && land[i_][j_]==1){
            dfs(land,i_,j_);
        }
       }
    }
}