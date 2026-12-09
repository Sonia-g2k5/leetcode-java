import java.util.*;

// LC 349. Intersection of Two Arrays (Easy)
// Pattern: Two HashSets + ArrayList
// Time: O(n + m) | Space: O(n + m)
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> seen1 = new HashSet<>();
        Set<Integer> seen2 = new HashSet<>();
        List<Integer> list = new ArrayList<>();

        for (int x : nums1) seen1.add(x);
        for (int x : nums2) seen2.add(x);

        for (int x : seen1) {
            if (seen2.contains(x)) {
                list.add(x);
            }
        }

        int[] arr = new int[list.size()];   // exact size, no leftover zeros
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);
        }
        return arr;
    }
}
