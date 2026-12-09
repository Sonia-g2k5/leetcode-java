import java.util.*;

// LC 1832. Check if the Sentence Is Pangram (Easy)
// Pattern: HashSet of distinct characters
// Time: O(n) | Space: O(1) (at most 26 letters)
class Solution {
    public boolean checkIfPangram(String sentence) {
        Set<Character> seen = new HashSet<>();
        for (char ch : sentence.toCharArray()) {
            seen.add(ch);
        }
        return seen.size() == 26;
    }
}
