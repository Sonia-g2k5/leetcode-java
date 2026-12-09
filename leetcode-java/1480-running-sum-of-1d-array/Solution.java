// LC 1480. Running Sum of 1d Array (Easy)
// Pattern: Prefix sum (in place)
// Time: O(n) | Space: O(1)
class Solution {
    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i] + nums[i - 1];
        }
        return nums;
    }
}
