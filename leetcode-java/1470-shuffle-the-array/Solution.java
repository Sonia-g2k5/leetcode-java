// LC 1470. Shuffle the Array (Easy)
// Pattern: Place values at calculated indexes
// Time: O(n) | Space: O(n)
class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] ans = new int[2 * n];
        for (int i = 0; i < n; i++) {
            ans[2 * i] = nums[i];            // x value
            ans[2 * i + 1] = nums[i + n];    // matching y value
        }
        return ans;
    }
}
