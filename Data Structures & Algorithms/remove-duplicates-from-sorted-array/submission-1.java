class Solution {
    public int removeDuplicates(int[] nums) {
        int l = 0, r = 1;
        while (r < nums.length) {
            if (nums[l] == nums[r]) {
                while (r < nums.length && nums[l] == nums[r]) {
                    r++;
                }
                if (r < nums.length && nums[l] != nums[r]) {
                    nums[l+1] = nums[r];
                    l++;
                }
            } else {
                l++;
            }
        }
        return l+1;
    }
}