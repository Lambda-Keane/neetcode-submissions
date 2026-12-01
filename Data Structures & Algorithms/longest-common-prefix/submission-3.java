class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder();
        sb.append(strs[0]);
        for (int i = 1; i < strs.length; i++) {
            String str = strs[i];
            int j = 0;
            while (j < str.length()) {
                if (j == sb.length() || sb.charAt(j) != str.charAt(j)) {
                    sb.setLength(j);
                    break;
                }
                j++;
            }
            sb.setLength(j);
        }
        return sb.toString();
    }
}