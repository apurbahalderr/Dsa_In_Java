class Solution {
    public int minDistance(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        int k = lcs(str1, str2);
        return (n - k) + (m - k);
    }
    private int lcs(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[] prev = new int[m + 1];
        int[] cur = new int[m + 1];
        for (int ind1 = 1; ind1 <= n; ind1++) {
            for (int ind2 = 1; ind2 <= m; ind2++) {
                if (s1.charAt(ind1 - 1) == s2.charAt(ind2 - 1)) {
                    cur[ind2] = 1 + prev[ind2 - 1];
                } else {
                    cur[ind2] = Math.max(prev[ind2], cur[ind2 - 1]);
                }
            }
            prev = cur.clone(); 
        }
        return prev[m];
    }
}