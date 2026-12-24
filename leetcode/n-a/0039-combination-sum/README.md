# Combination Sum

![Difficulty](https://img.shields.io/badge/Difficulty-N/A-red)

## Problem

Snap
Confluent
Yahoo
Walmart Labs
ByteDance

Given an array of **distinct** integers `candidates` and a target integer `target`, return *a list of all **unique combinations** of* `candidates` *where the chosen numbers sum to* `target` *.* You may return the combinations in **any order**.

The **same** number may be chosen from `candidates` an **unlimited number of times**. Two combinations are unique if the frequency of at least one of the chosen numbers is different.

The test cases are generated such that the number of unique combinations that sum up to `target` is less than `150` combinations for the given input.

 

Original
Java
 **Example 1:** 

```
Input: candidates = [2,3,6,7], target = 7
Output: [[2,2,3],[7]]
Explanation:
2 and 3 are candidates, and 2 + 2 + 3 = 7. Note that 2 can be used multiple times.
7 is a candidate, and 7 = 7.
These are the only two combinations.

```

 **Example 2:** 

```
Input: candidates = [2,3,5], target = 8
Output: [[2,2,2,2],[2,3,3],[3,5]]

```

 **Example 3:** 

```
Input: candidates = [2], target = 1
Output: []

```

 

 **Constraints:** 

- `1 <= candidates.length <= 30`
- `2 <= candidates[i] <= 40`
- All elements of `candidates` are **distinct**.
- `1 <= target <= 40`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 98.72%)  
**Memory:** 45.2 MB (beats 47.78%)  
**Submitted:** 2026-12-24T07:11:35.049Z  

```java
class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    ArrayList<Integer> ls = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] c, int target) {
        cum(c, target, 0);
        return ans;
    }

    public void cum(int[] c, int target, int start) {
        if (target == 0) {
            ans.add(new ArrayList<>(ls)); 
            return;
        }

        for (int i = start; i < c.length; i++) {
            if (c[i] <= target) {
                ls.add(c[i]);
                cum(c, target - c[i], i); 
                ls.remove(ls.size() - 1); 
            }
        }
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/combination-sum/)