import java.util.Arrays;

/** Video Stitching (LC 1024): fewest clips needed to cover the video from 0 to time, or -1 if impossible */
public class VideoStitching {

    // end      = how far the chosen clips cover
    // farthest = how far we could cover with one more clip
    // O(n log n) time for sorting, O(1) extra space (apart from sorting)
    static int videoStitching(int[][] clips, int time) {
        Arrays.sort(clips, (a, b) -> a[0] - b[0]);
        int i = 0;
        int end = 0;
        int farthest = 0;
        int count = 0;

        while (end < time) {                                      // goal not reached yet
            while (i < clips.length && clips[i][0] <= end) {      // this clip connects
                farthest = Math.max(farthest, clips[i][1]);
                i++;
            }
            if (farthest == end) {                                // nothing goes farther: gap
                return -1;
            }
            count++;                                              // choose the best clip
            end = farthest;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(videoStitching(new int[][]{{0, 2}, {0, 4}, {1, 5}, {3, 6}, {4, 7}}, 7));            // 2
        System.out.println(videoStitching(new int[][]{{0, 2}, {4, 6}, {8, 10}, {1, 9}, {1, 5}, {5, 9}}, 10));  // 3
        System.out.println(videoStitching(new int[][]{{0, 2}, {3, 5}}, 5));                                    // -1
        System.out.println(videoStitching(new int[][]{{0, 2}, {2, 5}}, 5));                                    // 2
        System.out.println(videoStitching(new int[][]{{0, 2}, {1, 2}}, 3));                                    // -1
        System.out.println(videoStitching(new int[][]{{1, 5}}, 5));                                            // -1
    }
}
