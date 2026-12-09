// LC 136. Single Number (Easy)
// Pattern: XOR (a ^ a = 0, a ^ 0 = a)
// Time: O(n) | Space: O(1)
class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int x : nums) {
            result ^= x;
        }
        return result;
    }
}
