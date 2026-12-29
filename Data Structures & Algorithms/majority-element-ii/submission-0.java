class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.merge(num, 1, Integer::sum);
            if (map.getOrDefault(num, -1) > nums.length/3 && !result.contains(num)) {
                result.add(num);
            }
        }
        return result;
    }
}