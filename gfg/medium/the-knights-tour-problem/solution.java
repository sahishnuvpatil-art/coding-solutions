class Solution {

    static int[] rows = {-2, -1, 1, 2, 2, 1, -1, -2};
    static int[] col = {1, 2, 2, 1, -1, -2, -2, -1};

    public boolean solve(int r, int c, int count,
                         ArrayList<ArrayList<Integer>> arr, int n) {

        // Base case: all cells visited
        if (count == n * n - 1) {
            return true;
        }

        for (int i = 0; i < 8; i++) {

            int ni = r + rows[i];
            int nj = c + col[i];

            // Check valid position and unvisited cell
            if (ni >= 0 && ni < n &&
                nj >= 0 && nj < n &&
                arr.get(ni).get(nj) == -2) {

                // Make a move
                arr.get(ni).set(nj, count + 1);

                if (solve(ni, nj, count + 1, arr, n)) {
                    return true;
                }

                // Backtrack
                arr.get(ni).set(nj, -2);
            }
        }

        return false;
    }

    public ArrayList<ArrayList<Integer>> knightTour(int n) {

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            ArrayList<Integer> temp = new ArrayList<>();

            for (int j = 0; j < n; j++) {
                temp.add(-2);
            }

            arr.add(temp);
        }

        arr.get(0).set(0, 0);

        return solve(0, 0, 0, arr, n) ? arr : new ArrayList<>();
    }
}