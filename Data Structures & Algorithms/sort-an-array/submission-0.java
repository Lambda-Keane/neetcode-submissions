class Solution {
    public int[] sortArray(int[] nums) {
        quickSort(nums);
        return nums;
    }
    private void quickSort(int[] nums) {
        int n = nums.length-1;
        partition(0, n, nums);
    }
    private void partition(int lo, int hi, int[] nums) {
        if (lo >= hi) return;
        int med = lo + (hi - lo)/2;

        int tmp = nums[med];
        nums[med] = nums[hi];
        nums[hi] = tmp;

        int i = 0, j = 0;
        while (j < hi) {
            if (nums[j] <= nums[hi]) {
                if (nums[j] < nums[i]) {
                    tmp = nums[j];
                    nums[j] = nums[i];
                    nums[i] = tmp;
                }
                i++;
            }
            j++;
        }

        tmp = nums[hi];
        nums[hi] = nums[i];
        nums[i] = tmp;

        partition(lo, i-1, nums);
        partition(i+1, hi, nums);
    }
}