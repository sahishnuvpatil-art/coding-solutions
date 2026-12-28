class Solution {
     public List<List<Integer>> combinationSum2(int[] c, int target) {
    Arrays.sort(c);
    List<List<Integer>> res = new ArrayList<List<Integer>>();
    List<Integer> path = new ArrayList<Integer>();
    solve(c, 0, target, path, res);
    return res;
}
void solve(int[] c, int cur, int target, List<Integer> path, List<List<Integer>> res) {
    if (target == 0) {
        res.add(new ArrayList(path));
        return ;
    }
    if (target < 0) return;
    for (int i = cur; i < c.length; i++){
        if (i > cur && c[i] == c[i-1]) continue;
        path.add(path.size(), c[i]);
        solve(c, i+1, target - c[i], path, res);
        path.remove(path.size()-1);
    }
}
}
