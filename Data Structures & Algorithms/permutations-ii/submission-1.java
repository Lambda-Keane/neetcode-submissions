class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        dfs(nums, result, set, cur);
        return result;
    }
    private void dfs(int[] nums, 
                    List<List<Integer>> result, 
                    Set<Integer> set,
                    List<Integer> cur) {
        if (cur.size() == nums.length) {
            result.add(new ArrayList<>(cur));
            return;
        }
        int i = 0;
        while (i < nums.length) {
            if (!set.add(i)) {
                i++;
                continue;
            }
            int num = nums[i];
            cur.add(num);

            dfs(nums, result, set, cur);

            set.remove(i);
            cur.removeLast();
            while (i < nums.length && nums[i] == num) {
                i++;
            }
        }
    }
}