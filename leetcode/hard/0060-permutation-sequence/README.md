# Permutation Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

The set `[1, 2, 3,..., n]` contains a total of `n!` unique permutations.

By listing and labeling all of the permutations in order, we get the following sequence for `n = 3`:

- `"123"`
- `"132"`
- `"213"`
- `"231"`
- `"312"`
- `"321"`

Given `n` and `k`, return the `kth` permutation sequence.

 

Original
Java
 **Example 1:** 

```
Input: n = 3, k = 3
Output: "213"

```

 **Example 2:** 

```
Input: n = 4, k = 9
Output: "2314"

```

 **Example 3:** 

```
Input: n = 3, k = 1
Output: "123"

```

 

 **Constraints:** 

- `1 <= n <= 9`
- `1 <= k <= n!`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.91%)  
**Memory:** 42.6 MB (beats 20.90%)  
**Submitted:** 2026-12-21T02:46:10.663Z  

```java

import java.util.*;

class Solution {
    public String getPermutation(int n, int k) {

        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            arr.add(i);
        }

        int f = 1;
        for (int i = 1; i < n; i++) {
            f = f * i;
        }

        k = k - 1;

        StringBuilder ans = new StringBuilder();
        while (arr.size() > 0) {

            int index = k / f;

            ans.append(arr.get(index));

            arr.remove(index);

            k = k % f;

            if (arr.size() > 0) {
                f = f / arr.size();
            }
        }

        return ans.toString();
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/permutation-sequence/)