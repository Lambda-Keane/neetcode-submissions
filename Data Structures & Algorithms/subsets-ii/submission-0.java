class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();
        dfs(nums, result, cur, 0);
        return result;
    }
    private void dfs(int[] nums, List<List<Integer>> result, List<Integer> cur, int index) {
        result.add(new ArrayList<>(cur));
        int i = index;
        while (i < nums.length) {
            int num = nums[i];
            cur.add(num);

            dfs(nums, result, cur, i+1);

            while (i < nums.length) {
                if (nums[i] != num) {
                    break;
                }
                i++;
            }
            cur.removeLast();
        }
    }
}
