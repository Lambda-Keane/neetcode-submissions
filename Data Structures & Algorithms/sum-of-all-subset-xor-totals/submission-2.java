class Solution {
    public int subsetXORSum(int[] nums) {
        int[] sum = new int[1];
        backtracking(nums, 0, 0, sum);
        return sum[0];
    }
    private void backtracking(int[] nums, int index, int cur, int[] sum) {
        for (int i = index; i < nums.length; i++) {
            cur ^= nums[i];
            
            sum[0] += cur;
            backtracking(nums, i+1, cur, sum);

            cur ^= nums[i];
        }
    }
}