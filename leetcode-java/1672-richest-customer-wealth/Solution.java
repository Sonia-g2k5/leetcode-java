// LC 1672. Richest Customer Wealth (Easy)
// Pattern: Row sums on a 2D array, keep the max
// Time: O(m * n) | Space: O(1)
class Solution {
    public int maximumWealth(int[][] accounts) {
        int max = 0;
        for (int i = 0; i < accounts.length; i++) {
            int sum = 0;                       // fresh total for each customer
            for (int j = 0; j < accounts[i].length; j++) {
                sum += accounts[i][j];
            }
            max = Math.max(max, sum);
        }
        return max;
    }
}
