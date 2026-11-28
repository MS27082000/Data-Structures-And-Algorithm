# Group Anagrams (LC 49)

**LeetCode:** [49](https://leetcode.com/problems/group-anagrams/)

**Problem:** Group the strings that are anagrams of each other.
`["eat","tea","tan","ate","nat","bat"]` → `[["eat","tea","ate"],["tan","nat"],["bat"]]`

**Brute force:** Compare each string with each group using an anagram check → O(n² · k).

**Key idea:** All anagrams share one *canonical form*. Compute it, and use it as the HashMap key.

**Dry run (sorted key):**
| word | key | map after |
|---|---|---|
| eat | aet | aet → [eat] |
| tea | aet | aet → [eat, tea] |
| tan | ant | ant → [tan] |
| ate | aet | aet → [eat, tea, ate] |
| nat | ant | ant → [tan, nat] |
| bat | abt | abt → [bat] |

## Approach 1: sorted string as key
```java
for (String s : strs) {
    char[] arr = s.toCharArray();
    Arrays.sort(arr);
    map.computeIfAbsent(new String(arr), k -> new ArrayList<>()).add(s);
}
return new ArrayList<>(map.values());
```
Simplest. Say this first. Cost per word: O(k log k).

## Approach 2: letter-count string as key (no sorting)
Two anagrams have the same 26 counts, so the counts can be the key. `"eat"` and `"tea"` both give `1#0#0#0#1#...#1#...`.
```java
public List<List<String>> groupAnagrams(String[] strs) {
    Map<String, List<String>> map = new HashMap<>();

    for (String s : strs) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        StringBuilder sb = new StringBuilder();
        for (int num : count) {
            sb.append(num).append('#');
        }
        String key = sb.toString();

        map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
    }

    return new ArrayList<>(map.values());
}
```
Cost per word: O(k + 26). Better when words are long. The `#` separator matters: without it, counts `1,11` and `11,1` both look like `111`.

| | Key | Cost per word |
|---|---|---|
| 1 | sorted chars | O(k log k) |
| 2 | 26 counts joined with `#` | O(k) |

**Complexity:** Time O(n · k log k) (or O(n · k) with counts). Space O(n · k).

**Edge cases:** `""` is its own group; a single string; all words are anagrams → one group.

**Interview traps**
- An `int[]` as a map key does not work (identity hash). Convert to a String.
- Join counts with a separator, or `"1" "11"` and `"11" "1"` look the same.
- Output order of groups does not matter.

**Pattern:** "group by a property" → HashMap with a canonical key.
