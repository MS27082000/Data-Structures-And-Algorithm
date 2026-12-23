# Greedy: Patterns and Templates (Theory)

**Idea:** At each step take the best choice **now** and never go back.

## Ask these 3 questions first
1. What do I decide at each step?
2. Do I need to sort? By start, end, ratio or profit?
3. Why will I never regret this choice? If a small example breaks it, think of **DP**.

## The 9 patterns

| # | Pattern | Clue in the question | Examples |
|---|---|---|---|
| 1 | **Reach / farthest limit** | can I reach, minimum jumps, cover a range | [Jump Game I](JumpGameI.md), [Jump Game II](JumpGameII.md), [Video Stitching](VideoStitching.md), [Minimum Taps](MinimumTaps.md) |
| 2 | **Sort by end, then pick** | most meetings, remove the fewest overlaps | [N Meetings](../merge-intervals/NMeetingsInOneRoom.md), [Non-overlapping Intervals](../merge-intervals/NonOverlappingIntervals.md) |
| 3 | **Sort, then match two sides** | two lists, or pair small with big | [Assign Cookies](AssignCookies.md), Boats to Save People (LC 881) |
| 4 | **Running sum, reset when bad** | sum goes negative, circular trip | Gas Station (LC 134), Maximum Subarray (LC 53) |
| 5 | **Heap: take the best now** | most frequent, smallest cost next | Task Scheduler (LC 621), Reorganize String (LC 767) |
| 6 | **Two passes** | each item depends on both neighbours | [Candy](Candy.md) |
| 7 | **Stack: remove a worse earlier item** | smallest number after removing digits | Remove K Digits (LC 402), Remove Duplicate Letters (LC 316) |
| 8 | **Custom sort order** | best order, best ratio, best profit | [Fractional Knapsack](FractionalKnapsack.md), [Job Sequencing](JobSequencing.md), Largest Number (LC 179) |
| 9 | **Track a range of possibilities** | wildcard, "can be anything" | [Valid Parenthesis with `*`](ValidParenthesisChecker.md) |

---

# Pattern 1 in depth: Reach / farthest limit

**Clue:** each item tells you **how far you can go**: `i + nums[i]`, a clip's end, or a tap's right side.

**Why it is safe:** a farther limit includes everything a nearer limit has. So keeping the farthest is never worse.

## The two variables

| Variable | Meaning |
|---|---|
| `end` | how far I can go with the moves I have **already counted** |
| `farthest` | how far I can go if I add **one more** move |

**Petrol story:** petrol lasts until `end`. On the way, note the best pump (`farthest`). When petrol is over, you must count one refill, and the new petrol lasts until `farthest`.

## Version A: can I reach the end? (Jump Game I)
Only `farthest` is needed, because we don't count moves.
```java
int farthest = 0;
for (int i = 0; i < nums.length; i++) {
    if (i > farthest) {
        return false;            // can't even stand here
    }
    farthest = Math.max(farthest, i + nums[i]);
}
return true;
```

## Version B: fewest moves (Jump Game II)
Count a move only when `end` is reached.
```java
int jumps = 0;
int end = 0;
int farthest = 0;
for (int i = 0; i < nums.length - 1; i++) {
    farthest = Math.max(farthest, i + nums[i]);
    if (i == end) {
        jumps++;
        end = farthest;
    }
}
return jumps;
```

## Version C: fewest pieces to cover a range (Video Stitching, Minimum Taps)
Sort by start, then check for a gap.
```java
Arrays.sort(items, (a, b) -> a[0] - b[0]);
int i = 0;
int end = 0;
int farthest = 0;
int count = 0;
while (end < target) {                                 // is my goal done?
    while (i < items.length && items[i][0] <= end) {   // are there items that connect?
        farthest = Math.max(farthest, items[i][1]);
        i++;
    }
    if (farthest == end) {
        return -1;                                     // stuck: gap
    }
    count++;
    end = farthest;
}
return count;
```

## Which version?

| | A | B | C |
|---|---|---|---|
| Question | can I reach? | fewest moves | fewest pieces to cover |
| Uses `end` | no | yes | yes |
| Needs sorting | no | no | yes |
| Can be impossible | yes, `false` | no, always reachable | yes, `-1` |

## Traps
1. Compare `i + nums[i]`, not only `nums[i]`.
2. `nums[i]` is the **length** of a jump, not the number of jumps.
3. Version B stops **before** the last index, or it counts one extra jump.
4. Version C: the outer loop checks the **goal** (`end < target`), not the items.
5. Version C is not Merge Intervals. You choose pieces, you don't join groups.

## Say it in an interview
"Every option I can reach costs the same one move, so I take the one that goes farthest. A farther reach is never worse, so the greedy choice is safe."
