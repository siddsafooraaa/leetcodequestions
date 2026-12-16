class Solution {
    public int swimInWater(int[][] grid) {
         int n = grid.length;

        int l = 0;
        int r = n * n - 1;
        int result = 0;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            boolean[][] visited = new boolean[n][n];

            if (isPossible(grid, 0, 0, mid, visited)) {
                result = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return result;
    }

    boolean isPossible(int[][] grid, int i, int j, int t,
                       boolean[][] visited) {

        int n = grid.length;

        if (i < 0 || i >= n || j < 0 || j >= n ||
            grid[i][j] > t || visited[i][j]) {
            return false;
        }

        if (i == n - 1 && j == n - 1) {
            return true;
        }

        visited[i][j] = true;

        // 4 directions
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int k = 0; k < 4; k++) {
            int nr = i + dr[k];
            int nc = j + dc[k];

            if (isPossible(grid, nr, nc, t, visited)) {
                return true;
            }
        }

        return false;
    }
}