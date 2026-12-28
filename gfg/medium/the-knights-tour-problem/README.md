# Knight's Tour

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer **n**, representing the size of an n × n chessboard. A Knight moves two cells in one direction and one cell perpendicular to that direction.

- Knight starts at the top-left corner (0, 0) of the board.
- Your task is to find a valid tour, in which the Knight visits every cell of the board exactly once. Return an n × n matrix in which each cell contains the order in which it is visited. 
- If a valid tour does not exist, return an empty list.  
- There can be multiple valid tours, you may return any one.

 **Examples:** 

```
Input: n = 5
Output: 
[[0, 11, 2, 17, 20],
[3, 16, 19, 12, 7],
[10, 1, 6, 21, 18],
[15, 4, 23, 8, 13],
[24, 9, 14, 5, 22]]
Explanation: A possible knight's tour in a 5 x 5 chessboard is given above where each number represents the step at which the Knight visits that cell, starting from (0, 0) as step 0.

``` ```
Input: n = 4
Output: []
Explanation: For n = 4, no sequence of knight moves can visit all 16 cells exactly once, starting from the top-left cell. Hence, the answer is an empty array [].
```

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T03:25:57.173Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/the-knights-tour-problem/1)