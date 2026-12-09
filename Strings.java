import java.util.*;

/** Medium/Hard string problems. */
public class Strings {
    // 1. Longest substring without repeating characters — O(n)
    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> last = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (last.containsKey(c)) left = Math.max(left, last.get(c) + 1);
            last.put(c, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    // 2. Group anagrams — O(n * k log k)
    public static List<List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> map = new HashMap<>();
        for (String word : words) {
            char[] chars = word.toCharArray();
            java.util.Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, x -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(map.values());
    }

    // 3. Longest palindromic substring — O(n^2)
    public static String longestPalindrome(String s) {
        if (s.isEmpty()) return "";
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            int a = expand(s, i, i), b = expand(s, i, i + 1);
            int len = Math.max(a, b);
            if (len > end - start + 1) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }
    private static int expand(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) { l--; r++; }
        return r - l - 1;
    }

    // 4. Minimum window substring — O(n)
    public static String minWindow(String s, String t) {
        if (t.isEmpty() || s.length() < t.length()) return "";
        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) need.put(c, need.getOrDefault(c, 0) + 1);
        int missing = t.length(), left = 0, bestStart = 0, bestLen = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (need.getOrDefault(c, 0) > 0) missing--;
            need.put(c, need.getOrDefault(c, 0) - 1);
            while (missing == 0) {
                if (right - left + 1 < bestLen) { bestLen = right - left + 1; bestStart = left; }
                char drop = s.charAt(left++);
                need.put(drop, need.getOrDefault(drop, 0) + 1);
                if (need.get(drop) > 0) missing++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }

    // 5. Decode encoded strings such as 3[a2[c]] — O(output length)
    public static String decodeString(String s) {
        Deque<Integer> counts = new ArrayDeque<>();
        Deque<StringBuilder> stack = new ArrayDeque<>();
        StringBuilder cur = new StringBuilder();
        int number = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) number = number * 10 + c - '0';
            else if (c == '[') { counts.push(number); stack.push(cur); cur = new StringBuilder(); number = 0; }
            else if (c == ']') {
                StringBuilder parent = stack.pop();
                int repeat = counts.pop();
                for (int i = 0; i < repeat; i++) parent.append(cur);
                cur = parent;
            } else cur.append(c);
        }
        return cur.toString();
    }
}
