
class Solution {
    public ArrayList<String> ratInMaze(int[][] maze) {
        ArrayList<String> ans = new ArrayList<>();

        int n = maze.length;
        int m = maze[0].length;

        boolean[][] vis = new boolean[n][m];

        solve(0, 0, maze, vis, ans, "");

        return ans;
    }

    void solve(int i, int j, int[][] maze, boolean[][] vis,
               ArrayList<String> ans, String temp) {

        if (i == maze.length - 1 && j == maze[0].length - 1) {
            ans.add(temp);
            return;
        }

        if (i < 0 || i >= maze.length || j < 0 ||
            j >= maze[0].length || maze[i][j] == 0 || vis[i][j]) {
            return;
        }

        vis[i][j] = true;

   
        solve(i + 1, j, maze, vis, ans, temp + "D");

        solve(i, j - 1, maze, vis, ans, temp + "L");

        solve(i, j + 1, maze, vis, ans, temp + "R");

        solve(i - 1, j, maze, vis, ans, temp + "U");

        vis[i][j] = false;
    }
}
