class Solution {
    public int subsetXORSum(int[] nums) {
        int[] sum = new int[1];
        backtracking(nums, 0, 0, sum, 0);
        return sum[0];
    }
    private void backtracking(int[] nums, int index, int cur, int[] sum, int lenCount) {
        for (int i = index; i < nums.length; i++) {
            lenCount++;
            if (lenCount == 1) {
                cur = nums[i];
            } else {
                cur ^= nums[i];
            }
            
            sum[0] += cur;
            backtracking(nums, i+1, cur, sum, lenCount);

            cur ^= nums[i];
            lenCount--;
        }
    }
}