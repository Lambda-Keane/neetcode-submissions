class Solution {
    public void rotate(int[] nums, int k) {
        if (k == 0 || k == nums.length) return;
        k %= nums.length;
        reverse(nums, 0, nums.length);
        reverse(nums, 0, k);
        reverse(nums, k, nums.length);
    }
    private void reverse(int[] nums, int start, int bound) {
        int i = start;
        int j = bound-1;
        while (i < j) {
            int tmp = nums[i];
            nums[i] = nums[j];
            nums[j] = tmp;
            i++;
            j--;
        }
    }
}