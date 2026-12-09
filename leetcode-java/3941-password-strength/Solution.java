import java.util.*;

// LC 3941. Password Strength (Medium)
// Pattern: HashSet of distinct characters + categorize each one
// Points: lowercase = 1, uppercase = 2, digit = 3, special (!@#$) = 5
// Time: O(n) | Space: O(1) (bounded set of possible characters)
class Solution {
    public int passwordStrength(String password) {
        Set<Character> seen = new HashSet<>();
        for (char ch : password.toCharArray()) {
            seen.add(ch);
        }

        int strength = 0;
        for (char ch : seen) {
            if (ch >= 'a' && ch <= 'z') {
                strength += 1;
            } else if (ch >= 'A' && ch <= 'Z') {
                strength += 2;
            } else if (ch >= '0' && ch <= '9') {
                strength += 3;
            } else {
                strength += 5;
            }
        }
        return strength;
    }
}
