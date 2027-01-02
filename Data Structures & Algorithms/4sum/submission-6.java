class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        if (nums.length < 4) return List.of();
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int i = 0, j, k, l;
        int sum = 0;
        while (i < nums.length-3) {
            int numI = nums[i];
            j = i+1;
            while (j < nums.length-2) {
                int numJ = nums[j];
                sum = numI + numJ; 
                if (numI > 0 && numJ > 0 && sum < numI) {
                    break;
                }
                k = j+1;
                l = nums.length-1;
                while (k < l) {
                    int numK = nums[k];
                    int numL = nums[l];
                    int tmpSum = sum + numK;
                    if (numK > 0 && tmpSum < sum) {
                        break;
                    }
                    tmpSum += numL;
                    if (numL > 0 && tmpSum < sum) {
                        break;
                    }
                    if (tmpSum == target) {
                        result.add(List.of(numI, numJ, numK, numL));
                        while (k < l && numL == nums[l]) {
                            l--;
                        }
                        while (k < l && numK == nums[k]) {
                            k++;
                        }
                    } else if (tmpSum > target) {
                        while (k < l && numL == nums[l]) {
                            l--;
                        }
                    } else {
                        while (k < l && numK == nums[k]) {
                            k++;
                        }
                    }
                }
                while (j < nums.length-2 && numJ == nums[j]) {
                    j++;
                }
            }
            while (i < nums.length-3 && numI == nums[i]) {
                i++;
            }
        }
        return result;
    }
}