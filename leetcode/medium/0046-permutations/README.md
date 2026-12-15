# Permutations

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array `nums` of distinct integers, return all the possible permutations. You can return the answer in  **any order**.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,3]
Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]

```

 **Example 2:** 

```
Input: nums = [0,1]
Output: [[0,1],[1,0]]

```

 **Example 3:** 

```
Input: nums = [1]
Output: [[1]]

```

 

 **Constraints:** 

- 1 <= nums.length <= 6
- -10 <= nums[i] <= 10
- All the integers of nums are unique.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 9.99%)  
**Memory:** 45.2 MB (beats 16.55%)  
**Submitted:** 2026-12-15T03:24:49.684Z  

```java
class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        List<Integer> temp = new ArrayList<>();
        solve(nums,set,temp,list);
        return list;
    }
    private void solve(int[] arr,Set<Integer> set,List<Integer> temp,List<List<Integer>> list){
        if(temp.size() == arr.length){
            list.add(new ArrayList(temp));
            return;
        }
        for(int i=0;i<arr.length;i++){
            if(!set.contains(arr[i])){
                temp.add(arr[i]);
                set.add(arr[i]);
                solve(arr,set,temp,list);
                set.remove(arr[i]);
                temp.remove(temp.size()-1);
            }
        }
    }

}
```

---

[View on LeetCode](https://leetcode.com/problems/permutations/)