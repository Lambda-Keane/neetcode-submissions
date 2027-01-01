class Solution {
    public int rob(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }
        if (nums.length == 2) {
            return Math.max(nums[0], nums[1]);
        }
        int[] dp = new int[nums.length];
        int i = nums.length-1;
        dp[i] = nums[i--]; dp[i] = nums[i--];
        dp[i] = nums[i] + dp[i+2];
        i--;
        while (i >= 0) {
            dp[i] = nums[i] + Math.max(dp[i+2], dp[i+3]);
            i--;
        }
        return Math.max(dp[0], dp[1]);
    }
}
