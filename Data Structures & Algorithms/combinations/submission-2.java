class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();
        dfs(result, cur, 1, n, k);
        return result;
    }
    private void dfs(List<List<Integer>> result, List<Integer> cur, int num, int n, int k) {
        if (cur.size() == k) {
            result.add(new ArrayList<>(cur));
            return;
        }
        for (int i = num; i <= n && i <= n-k+num; i++) {
            cur.add(i);
            
            dfs(result, cur, i+1, n, k);

            cur.removeLast();
        }
    }
}