class Solution {
    public int maxDistance(int[][] grid) {
        Queue<int[]> q=new LinkedList<>();
        int n=grid.length;
        int directions=-1;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    q.add(new int[]{i,j});
                }
            }
        }
        if(q.isEmpty() || q.size()==n*n ){
            return -1;
        }
        while(!q.isEmpty()){
            int size=q.size();
            
            
            int[][] direction={
                {-1,0},
                {1,0},
                {0,1},
                {0,-1}
            };
            for(int i=0;i<size;i++){
                int[] curr=q.poll();
                int r=curr[0];
                int c=curr[1];
             
              for(int[] dir:direction){
                int nr=r+dir[0];
                int nc=c+dir[1];

                if(nr>=0 && nr<n && nc>=0 && nc<n && grid[nr][nc]==0){
                    grid[nr][nc]=1;
                    q.add(new int[]{nr,nc});
                }
              }
            }
            directions++;
        }
        return directions;
    }
}