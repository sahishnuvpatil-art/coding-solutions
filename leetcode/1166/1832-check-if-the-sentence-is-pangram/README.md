# Check if the Sentence Is Pangram

![Difficulty](https://img.shields.io/badge/Difficulty-1166-red)

## Problem

Goldman Sachs
Bloomberg
Meta
Google
Microsoft

A **pangram** is a sentence where every letter of the English alphabet appears at least once.

Given a string `sentence` containing only lowercase English letters, return `true` *if* `sentence` *is a **pangram**, or* `false` *otherwise.* 

 

Original
Java
 **Example 1:** 

```
Input: sentence = "thequickbrownfoxjumpsoverthelazydog"
Output: true
Explanation: sentence contains at least one of every letter of the English alphabet.

```

 **Example 2:** 

```
Input: sentence = "leetcode"
Output: false

```

 

 **Constraints:** 

- `1 <= sentence.length <= 1000`
- `sentence` consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 72.41%)  
**Memory:** 42.8 MB (beats 9.35%)  
**Submitted:** 2026-12-17T03:32:11.383Z  

```java
class Solution {
    public boolean checkIfPangram(String sentence) {
        boolean []  size =new boolean [26];
        for(int i=0;i<sentence.length();i++){
            char ch=sentence.charAt(i);
            int character=ch-'a';
            size[character]=true;
        }
        for(int i=25;i>=0;i--){
            if(!size[i]){
                return false;
            }
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-if-the-sentence-is-pangram/)