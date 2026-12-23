# Minimum Number of Taps to Water a Garden (LC 1326)

**Problem:** The garden is from `0` to `n`. Tap `i` waters `[i - ranges[i], i + ranges[i]]`. Return the **fewest taps** that water the whole garden, or `-1`.

**Pattern:** Greedy, [Reach / farthest limit](GreedyPatterns.md). Each tap is a clip, so it becomes [Video Stitching](VideoStitching.md) with `time = n`.

**Brute force:** Try every group of taps. O(2ⁿ).

**Optimal**
1. Make an interval for every tap.
2. Sort by start.
3. Same two loops as Video Stitching, with `end` and `farthest`.

**Intuition:** All taps that connect to the watered part cost the same, 1 tap. So open the one that waters farthest.

**Example:** `n = 5`, `ranges = [3,4,1,1,0,0]`. Tap 1 waters `[-3, 5]`, which covers the whole garden, so the answer is **1**.

**Complexity:** Time O(n log n), Space O(n).

**Better, without sorting, O(n):** keep `reach[left]` = the farthest `right` for each `left`, then run the Jump Game II loop. Here `left` is an array index, so use `max(0, i - ranges[i])`.

**Edge cases:** all ranges 0 (`-1`), one tap covers everything, only the last tap works, a gap in the middle.

**Interview traps**
- There are **`n + 1` taps**, so the inner loop is `j <= n`, not `j < n`.
- The outer loop is `end < n` (is the garden covered?), not `j < n`. Otherwise it keeps going after the garden is covered and wrongly returns `-1`.
- A negative start is fine when you sort. It only crashes when used as an array index.

**How to explain:** "Each tap is an interval, so I need the fewest intervals that cover 0 to n. I sort by start, and each time I open the tap that connects and reaches farthest."
