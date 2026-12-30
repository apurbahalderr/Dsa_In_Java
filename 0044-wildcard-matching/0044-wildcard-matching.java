class Solution {
    public boolean isMatch(String str, String pat) {
        int n = str.length();
        int m = pat.length();
        boolean[] prev = new boolean[n + 1];
        boolean[] curr = new boolean[n + 1];
        prev[0] = true;
        for (int i = 1; i <= m; i++) {
            curr[0] = (pat.charAt(i - 1) == '*') && prev[0];
            for (int j = 1; j <= n; j++) {
                if (pat.charAt(i - 1) == str.charAt(j - 1) || pat.charAt(i - 1) == '?') {
                    curr[j] = prev[j - 1];
                }
                else if (pat.charAt(i - 1) == '*') {
                    curr[j] = prev[j] || curr[j - 1];
                }
                else {
                    curr[j] = false;
                }
            }
            prev = curr.clone();
        }
        return prev[n];  
    }
}