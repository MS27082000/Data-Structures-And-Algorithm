import java.util.*;

/** Find All Anagrams in a String (LC 438): start indices of p's anagrams in s. */
public class FindAllAnagrams {

    // Standard fixed-size sliding window (left, right) with two 26-arrays. O(26 * n) time, O(1) space
    static List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s.length() < p.length()) return result;

        int[] pCount = new int[26];
        int[] windowCount = new int[26];
        for (char c : p.toCharArray()) {
            pCount[c - 'a']++;
        }

        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            // 1. add the new letter on the right
            windowCount[s.charAt(right) - 'a']++;

            // 2. window became too big, remove the letter on the left
            if (right - left + 1 > p.length()) {
                windowCount[s.charAt(left) - 'a']--;
                left++;
            }

            // 3. window size is exactly p.length(), compare counts
            if (right - left + 1 == p.length()) {
                if (Arrays.equals(pCount, windowCount)) {
                    result.add(left);   // left is the start index
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(findAnagrams("cbaebabacd", "abc")); // [0, 6]
        System.out.println(findAnagrams("abab", "ab"));        // [0, 1, 2]
        System.out.println(findAnagrams("a", "ab"));           // []
    }
}
