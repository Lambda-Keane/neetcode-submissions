class Solution {
    public boolean validPalindrome(String s) {
        int m = s.length()/2;
        int n = s.length()-1;
        boolean f1 = false;
        int err = 0;
        int i = 0;
        while (i < m) {
            if (s.charAt(i) != s.charAt(n-i)) {
                if (err == 1) {
                    f1 = true;
                    break;
                }
                err++;
                if (s.charAt(i+1) == s.charAt(n-i)) {
                    i++;
                    n++;
                }
                else {
                    f1 = true;
                    break;
                }
            } else {
                i++;
            }
        }
        if (!f1) return true;
        n = s.length()-1;
        err = 0;
        i = 0;
        while (i < m) {
            if (s.charAt(i) != s.charAt(n-i)) {
                if (err == 1) return false;
                err++;
                if (s.charAt(i) == s.charAt(n-i-1)) n--;
                else return false;
            } else {
                i++;
            }
        }
        return true;
    }
}