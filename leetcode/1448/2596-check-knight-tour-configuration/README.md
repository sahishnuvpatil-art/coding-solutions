# Check Knight Tour Configuration

![Difficulty](https://img.shields.io/badge/Difficulty-1448-red)

## Problem

Meta
Google
Amazon

There is a knight on an `n x n` chessboard. In a valid configuration, the knight starts **at the top-left cell** of the board and visits every cell on the board **exactly once**.

You are given an `n x n` integer matrix `grid` consisting of distinct integers from the range `[0, n * n - 1]` where `grid[row][col]` indicates that the cell `(row, col)` is the `grid[row][col]th` cell that the knight visited. The moves are **0-indexed**.

Return `true` *if* `grid` *represents a valid configuration of the knight's movements or* `false` *otherwise*.

 **Note** that a valid knight move consists of moving two squares vertically and one square horizontally, or two squares horizontally and one square vertically. The figure below illustrates all the possible eight moves of a knight from some cell.

 

Original
Java
 **Example 1:** 

```
Input: grid = [[0,11,16,5,20],[17,4,19,10,15],[12,1,8,21,6],[3,18,23,14,9],[24,13,2,7,22]]
Output: true
Explanation: The above diagram represents the grid. It can be shown that it is a valid configuration.

```

 **Example 2:** 

```
Input: grid = [[0,3,6],[5,8,1],[2,7,4]]
Output: false
Explanation: The above diagram represents the grid. The 8th move of the knight is not valid considering its position after the 7th move.

```

 

 **Constraints:** 

- `n == grid.length == grid[i].length`
- `3 <= n <= 7`
- `0 <= grid[row][col] < n * n`
- All integers in `grid` are **unique**.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 46 MB (beats 12.89%)  
**Submitted:** 2026-12-24T08:26:36.108Z  

```java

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

```

---

[View on LeetCode](https://leetcode.com/problems/check-knight-tour-configuration/)