class Solution {
    int[] parent;
    int[] rank;
    public int makeConnected(int n, int[][] connections) {
        parent=new int[n];
        rank=new int[n];
        if(connections.length<n-1){
            return -1;
        }
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        int components=n;
        for(int[] i:connections){
            if(find(i[0])!=find(i[1])){
                union(i[0],i[1]);
                components--;
            }
        }
        return components-1;
    }
    public void union(int x,int y){
        int xparent=find(x);
        int yparent=find(y);
        if(xparent==yparent){
            return;
        }
        if(rank[xparent]>rank[yparent]){
            parent[yparent]=xparent;
        }else if(rank[xparent]<rank[yparent]){
            parent[xparent]=yparent;
        }else{
            parent[xparent]=yparent;
            rank[yparent]++;
        }
    }
    public int find(int x){
        if(x==parent[x]){
            return x;
        }
       return parent[x]=find(parent[x]);
    }
}