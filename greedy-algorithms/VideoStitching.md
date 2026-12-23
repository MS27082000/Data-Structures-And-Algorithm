# Video Stitching (LC 1024)

**Problem:** Each clip is `[start, end]`. Return the **fewest clips** that cover the video from `0` to `time`, or `-1` if impossible.

**Pattern:** Greedy, [Reach / farthest limit](GreedyPatterns.md). It is Jump Game II with clips.

**Brute force:** Try every group of clips and keep the smallest one that covers everything. O(2ⁿ).

**Optimal:** Sort by start. Keep two numbers:
- `end`: how far the clips I have **chosen** cover
- `farthest`: how far I could cover with **one more** clip

1. Look at every clip with `start <= end` (it connects) and keep the biggest end in `farthest`.
2. If `farthest == end`, nothing takes me farther, so return `-1`.
3. Otherwise choose that clip: `count++`, `end = farthest`.
4. Stop when `end >= time`.

**Intuition:** All connecting clips cost the same, 1 clip. So take the one that goes farthest.

**Example:** `[0,2] [0,4] [1,5] [3,6] [4,7]`, `time = 7`

| Round | Clips that connect | `farthest` | `count` | `end` |
|---|---|---|---|---|
| 1 | [0,2], [0,4] | 4 | 1 | 4 |
| 2 | [1,5], [3,6], [4,7] | 7 | 2 | 7 |

**Complexity:** Time O(n log n) for sorting. Extra space O(1), apart from sorting.

**Edge cases:** no clip starts at 0, a gap in the middle, a clip inside another clip (`max` ignores it), clips that go past `time`.

**Interview traps**
- **It is not Merge Intervals.** Merging counts groups. Here we choose the fewest clips.
- **Use `while`, not one `for` loop.** After choosing a clip, the same clip `i` must be checked again with the new `end`.
- The outer loop is `end < time` (is the goal done?), not `i < clips.length`.
- Don't skip the last clip with `clips.length - 1`.
- `Arrays.sort(clips)` crashes on a 2D array. Give it a comparator.

**How to explain:** "I sort by start. Among all clips that connect to what I have covered, I choose the one that ends farthest, because it covers everything the others would. If none goes farther, there is a gap and I return -1."
