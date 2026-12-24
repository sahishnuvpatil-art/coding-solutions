
class Solution {

    static int[] rows = {-2, -2, -1, -1, 1, 1, 2, 2};
    static int[] col = {-1, 1, -2, 2, -2, 2, -1, 1};

    public boolean solve(int count, int i, int j, int[][] grid, int n) {

        if (count == n * n - 1) {
            return true;
        }

        for (int k = 0; k < 8; k++) {

            int ni = i + rows[k];
            int nj = j + col[k];

            if (ni >= 0 && ni < n && nj >= 0 && nj < n
                    && grid[ni][nj] == count + 1) {

                if (solve(count + 1, ni, nj, grid, n)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean checkValidGrid(int[][] grid) {

        int n = grid.length;

        if (grid[0][0] != 0) {
            return false;
        }

        return solve(0, 0, 0, grid, n);
    }
}
