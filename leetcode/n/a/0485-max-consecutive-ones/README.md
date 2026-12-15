# Max Consecutive Ones

![Difficulty](https://img.shields.io/badge/Difficulty-N/A-red)

## Problem

Careem
Accenture
Wipro
Cognizant
Bloomberg

Given a binary array `nums`, return  *the maximum number of consecutive* `1` *'s in the array*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,0,1,1,1]
Output: 3
Explanation: The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.

```

 **Example 2:** 

```
Input: nums = [1,0,1,1,0,1]
Output: 2

```

 

 **Constraints:** 

- 1 <= nums.length <= 105
- nums[i] is either 0 or 1.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 99.42%)  
**Memory:** 51.9 MB (beats 77.13%)  
**Submitted:** 2026-12-15T03:35:24.759Z  

```java
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int mc=0;
        int c=0;

        for(int i =0;i<nums.length;i++){
            if(nums[i]==1){
                c++;
               
         
        }else{
            c=0;
        }
        if(c>mc)mc=c;
       
    }
     return mc;
}
}
```

---

[View on LeetCode](https://leetcode.com/problems/max-consecutive-ones/)