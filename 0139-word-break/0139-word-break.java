class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        int n = s.length();

        boolean[] dp = new boolean[n + 1];
        dp[0] = true;

        int maxLen = 0;
        for (String w : wordDict) maxLen = Math.max(maxLen, w.length());

        for (int i = 0; i < n; i++) {
            if (!dp[i]) continue;

            for (int len = 1; len <= maxLen && i + len <= n; len++) {
                if (dict.contains(s.substring(i, i + len))) {
                    dp[i + len] = true;
                }
            }
        }
        return dp[n];
    }
}