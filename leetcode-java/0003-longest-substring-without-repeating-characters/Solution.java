import java.util.*;

// LC 3. Longest Substring Without Repeating Characters (Medium)
// Pattern: Sliding Window + HashSet
// Time: O(n) | Space: O(k) where k = distinct characters in the window
class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> seen = new HashSet<>();
        int left = 0;
        int max = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            while (seen.contains(ch)) {      // duplicate: shrink from the left
                seen.remove(s.charAt(left));
                left++;
            }

            seen.add(ch);
            max = Math.max(max, right - left + 1);
        }
        return max;
    }
}
