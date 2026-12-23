import java.util.Arrays;

/** Minimum Number of Taps to Open to Water a Garden (LC 1326): fewest taps to cover 0 to n, or -1 */
public class MinimumTaps {

    // Turn each tap into an interval, then solve it exactly like Video Stitching.
    // O(n log n) time, O(n) space
    static int minTaps(int n, int[] ranges) {
        int[][] range = new int[n + 1][2];
        for (int i = 0; i <= n; i++) {
            range[i][0] = i - ranges[i];
            range[i][1] = i + ranges[i];
        }
        Arrays.sort(range, (a, b) -> a[0] - b[0]);

        int j = 0;
        int end = 0;
        int farthest = 0;
        int count = 0;

        while (end < n) {                                 // garden not covered yet
            while (j <= n && range[j][0] <= end) {        // n + 1 taps, so j <= n
                farthest = Math.max(farthest, range[j][1]);
                j++;
            }
            if (farthest == end) {                        // nothing goes farther: gap
                return -1;
            }
            count++;
            end = farthest;
        }
        return count;
    }

    // Without sorting: reach[left] = farthest right for that left, then the Jump Game II loop. O(n) time, O(n) space
    static int minTapsLinear(int n, int[] ranges) {
        int[] reach = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            int left = Math.max(0, i - ranges[i]);        // left is an array index, so it can't be negative
            int right = Math.min(n, i + ranges[i]);
            reach[left] = Math.max(reach[left], right);
        }

        int taps = 0;
        int end = 0;
        int farthest = 0;
        for (int i = 0; i < n; i++) {
            farthest = Math.max(farthest, reach[i]);
            if (i == end) {
                if (farthest == end) {
                    return -1;
                }
                taps++;
                end = farthest;
            }
        }
        return taps;
    }

    static void run(int n, int[] ranges) {
        System.out.println(minTaps(n, ranges) + " " + minTapsLinear(n, ranges));
    }

    public static void main(String[] args) {
        run(5, new int[]{3, 4, 1, 1, 0, 0});           // 1 1
        run(3, new int[]{0, 0, 0, 0});                 // -1 -1
        run(7, new int[]{1, 2, 1, 0, 2, 1, 0, 1});     // 3 3
        run(1, new int[]{0, 1});                       // 1 1  (only the last tap works)
        run(4, new int[]{1, 0, 0, 0, 1});              // -1 -1  (gap in the middle)
    }
}
