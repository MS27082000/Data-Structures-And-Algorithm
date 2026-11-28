# Find All Anagrams in a String (LC 438)

**LeetCode:** [438](https://leetcode.com/problems/find-all-anagrams-in-a-string/)

**Problem:** Return all start indices of substrings of `s` that are anagrams of `p`.
`s = "cbaebabacd"`, `p = "abc"` → `[0, 6]`

**Brute force:** Check every substring of length `|p|` with an anagram check → O(n · k).

**Key idea:** An anagram of `p` is a window of length `|p|` with the same letter counts. As the window slides by one, only two letters change: one enters, one leaves. So update the counts in O(1) instead of recounting.

**Standard sliding window (left, right):**
```java
int left = 0;
for (int right = 0; right < s.length(); right++) {
    windowCount[s.charAt(right) - 'a']++;              // 1. add right letter

    if (right - left + 1 > p.length()) {               // 2. too big, remove left letter
        windowCount[s.charAt(left) - 'a']--;
        left++;
    }

    if (right - left + 1 == p.length()) {              // 3. right size, compare
        if (Arrays.equals(pCount, windowCount)) result.add(left);
    }
}
```
`pCount` = letter counts of `p`. `windowCount` = letter counts of the current window. Equal arrays means anagram, and `left` is the start index.

**Dry run (`s = "cbaebabacd"`, `p = "abc"`):**
| right | window | anagram? |
|---|---|---|
| 0, 1 | c, cb | window too small |
| 2 | cba | yes → add `left = 0` |
| 3 | bae | no |
| 4 | aeb | no |
| 5 | eba | no |
| ... | | |
| 8 | bac | yes → add `left = 6` |

**Complexity:** Time O(26 · n) ≈ O(n). Space O(1).
(To make it truly O(n), track a `matches` counter instead of scanning 26 values.)

**Edge cases:** `|s| < |p|` → empty; overlapping matches (`"abab"`, `"ab"` → 0, 1, 2).

**Interview traps**
- Compare only when the window size equals `p.length()`.
- Remove the left letter *before* moving `left`.
- Add `left` (the start of the window) to the answer, not `right`.

**Pattern:** "anagram inside a longer string" → fixed window + count array.
