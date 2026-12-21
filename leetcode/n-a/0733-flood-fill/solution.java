
class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int n = image.length;
        int m = image[0].length;

        int org = image[sr][sc];

        if(org == color) return image;

        boolean[][] vis = new boolean[n][m];

        solve(sr, sc, image, vis, color, org, n, m);

        return image;
    }

    int[] rows = {-1, 0, 1, 0};
    int[] cols = {0, 1, 0, -1};

    void solve(int i, int j, int[][] arr, boolean[][] vis,
               int color, int org, int n, int m) {

        vis[i][j] = true;
        arr[i][j] = color;

        for(int it = 0; it < 4; it++) {

            int ni = i + rows[it];
            int nj = j + cols[it];

            if(ni >= 0 && ni < n &&
               nj >= 0 && nj < m &&
               !vis[ni][nj] &&
               arr[ni][nj] == org) {

                solve(ni, nj, arr, vis, color, org, n, m);
            }
        }
    }
}
