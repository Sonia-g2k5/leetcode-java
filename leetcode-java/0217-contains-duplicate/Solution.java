import java.util.*;

// LC 217. Contains Duplicate (Easy)
// Pattern: HashSet
// Time: O(n) | Space: O(n)
class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            seen.add(x);
        }
        return seen.size() < nums.length;   // smaller set means duplicates existed
    }
}
