import java.util.*;

/** Group Anagrams (LC 49): group strings that are anagrams of each other. */
public class GroupAnagrams {

    // Approach 1: sorted string is the same for all anagrams, so use it as the map key. O(n * k log k)
    static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            map.computeIfAbsent(new String(arr), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }

    // Approach 2: no sorting. Key = 26 letter counts joined with '#'. O(n * k)
    static List<List<String>> groupAnagramsCount(String[] strs) {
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

    public static void main(String[] args) {
        String[] in = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(in));       // [[eat, tea, ate], [bat], [tan, nat]] (order may vary)
        System.out.println(groupAnagramsCount(in));   // same groups, different order is fine
        System.out.println(groupAnagrams(new String[]{""}));  // [[]]
    }
}
