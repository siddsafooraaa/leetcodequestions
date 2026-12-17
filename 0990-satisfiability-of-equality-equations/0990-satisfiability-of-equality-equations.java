class Solution {
    int[] rank = new int[26];
    int[] parent = new int[26];
    public boolean equationsPossible(String[] equations) {
        // Initially, every character is its own parent
        for (int i = 0; i < 26; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
        // First process all equality equations
        for (String s : equations) {
            if (s.charAt(1) == '=') {
                union(s.charAt(0) - 'a', s.charAt(3) - 'a');
            }
        }
        // Now check inequality equations
        for (String s : equations) {
            if (s.charAt(1) == '!') {
                int x = find(s.charAt(0) - 'a');
                int y = find(s.charAt(3) - 'a');
                if (x == y) {
                    return false;
                }
            }
        }
        return true;
    }
    void union(int x, int y) {

        int xParent = find(x);
        int yParent = find(y);

        if (xParent == yParent) {
            return;
        }

        if (rank[xParent] > rank[yParent]) {

            parent[yParent] = xParent;

        }
        else if (rank[xParent] < rank[yParent]) {

            parent[xParent] = yParent;

        }
        else {

            parent[xParent] = yParent;
            rank[yParent]++;
        }
    }

    int find(int x) {

        if (x == parent[x]) {
            return x;
        }

        return parent[x] = find(parent[x]);
    }
}
