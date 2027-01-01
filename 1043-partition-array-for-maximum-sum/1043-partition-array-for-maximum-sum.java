class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n = arr.length;
        int[] dp = new int[k];
        for (int i = n - 1; i >= 0; i--) {
            int maxSum = 0;
            int subMax = 0;
            for (int len = 1; len <= k && i + len <= n; len++) {
                subMax = Math.max(subMax, arr[i + len - 1]);
                int total = subMax * len + (i + len < n ? dp[(i + len) % k] : 0);
                maxSum = Math.max(maxSum, total);
            }
            dp[i % k] = maxSum;
        }
        return dp[0];
    }
}