class Solution {
    private int solve(int[] arr, int i, int k, int[] dp) {
        int n = arr.length;
        if(i == n) return 0;
        if(dp[i] != -1) return dp[i];
        int max = 0;
        int ans = 0;
        for(int j=1; j<=k && i+j<=n; j++) {
            max = Math.max(max, arr[i+j-1]);
            int current = (j * max) + solve(arr, i+j, k, dp);
            ans = Math.max(ans, current);
        }
        return dp[i] = ans;
    }
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int[] dp = new int[arr.length+1];
        Arrays.fill(dp, -1);
        return solve(arr, 0, k, dp);
    }
}