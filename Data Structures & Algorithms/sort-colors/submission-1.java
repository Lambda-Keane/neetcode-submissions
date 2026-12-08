class Solution {
    public void sortColors(int[] nums) {
        int[] bucket = new int[3];
        for (int num : nums) {
            bucket[num]++;
        }
        int i = 0, j = 0;
        while (i < bucket.length && j < nums.length) {
            if (bucket[i] == 0) {
                i++;
            } else {
                nums[j++] = i;
                bucket[i]--;
            }
        }
    }
}