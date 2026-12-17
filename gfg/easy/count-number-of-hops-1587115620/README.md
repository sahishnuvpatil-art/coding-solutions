# Count Ways with 3 Moves

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A child is running up a staircase with n steps and can hop either 1 step, 2 steps, or 3 steps at a time. Return the of count how many possible ways the child can run up the stairs.

 **Examples:** 

```
Input: n = 3
Output: 4
Explanation: The following are 4 different ways
1 step + 1 step + 1 step 
1 step + 2 steps 
2 steps + 1 step 
3 steps
``` ```
Input: n = 4
Output: 7
Explanation: Below are the 7 ways to reach 4th step:
1 step + 1 step + 1 step + 1 step
1 step + 2 steps + 1 step
2 step + 1 step + 1 step
1 step + 1 step + 2 steps
2 steps + 2 steps
3 steps + 1 step
1 step + 3 steps
``` ```
Input: n = 1
Output: 1
```

## Solution

**Language:** Java  
**Runtime:** 0.83 s  
**Memory:** N/A  
**Submitted:** 2026-12-17T04:43:04.848Z  

```java
class Solution {

    static int countWays(int n) {
        return solve(0,n);
    }
    static int solve(int curr , int n){
        if(curr==n)return 1;
        if(curr>n)return 0;
        int c1=solve(curr+1,n);
        int c2=solve(curr+2,n);
        int c3=solve(curr+3,n);
        
        return c1+c2+c3;
        
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-number-of-hops-1587115620/1)