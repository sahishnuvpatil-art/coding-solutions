# Combination Sum II

![Difficulty](https://img.shields.io/badge/Difficulty-N/A-red)

## Problem

Rakuten
Snap
ByteDance
Walmart Labs
Adobe

Given a collection of candidate numbers (`candidates`) and a target number (`target`), find all unique combinations in `candidates` where the candidate numbers sum to `target`.

Each number in `candidates` may only be used **once** in the combination.

 **Note:**  The solution set must not contain duplicate combinations.

 

Original
Java
 **Example 1:** 

```
Input: candidates = [10,1,2,7,6,1,5], target = 8
Output: 
[
[1,1,6],
[1,2,5],
[1,7],
[2,6]
]

```

 **Example 2:** 

```
Input: candidates = [2,5,2,1,2], target = 5
Output: 
[
[1,2,2],
[5]
]

```

 

 **Constraints:** 

- `1 <= candidates.length <= 100`
- `1 <= candidates[i] <= 50`
- `1 <= target <= 30`

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 39.20%)  
**Memory:** 45.2 MB (beats 7.95%)  
**Submitted:** 2026-12-28T04:15:45.432Z  

```java
class Solution {
     public List<List<Integer>> combinationSum2(int[] cand, int target) {
    Arrays.sort(cand);
    List<List<Integer>> res = new ArrayList<List<Integer>>();
    List<Integer> path = new ArrayList<Integer>();
    dfs(cand, 0, target, path, res);
    return res;
}
void dfs(int[] cand, int cur, int target, List<Integer> path, List<List<Integer>> res) {
    if (target == 0) {
        res.add(new ArrayList(path));
        return ;
    }
    if (target < 0) return;
    for (int i = cur; i < cand.length; i++){
        if (i > cur && cand[i] == cand[i-1]) continue;
        path.add(path.size(), cand[i]);
        dfs(cand, i+1, target - cand[i], path, res);
        path.remove(path.size()-1);
    }
}
}

```

---

[View on LeetCode](https://leetcode.com/problems/combination-sum-ii/)