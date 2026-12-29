class Solution {
    public int minDistance(String start, String target) {
        int n = start.length(); 
        int m = target.length(); 
        int[] prev = new int[m + 1];
        int[] cur = new int[m + 1];
        for (int j = 0; j <= m; j++) {
            prev[j] = j;
        }
        for (int i = 1; i <= n; i++) {
            cur[0] = i;
            for (int j = 1; j <= m; j++) {
                if (start.charAt(i - 1) == target.charAt(j - 1)) {
                    cur[j] = prev[j - 1];
                } 
                else {
                    cur[j] = 1 + Math.min(prev[j - 1], Math.min(prev[j], cur[j - 1]));
                }
            }
            System.arraycopy(cur, 0, prev, 0, m + 1);  
        }
        return prev[m];
    }
}