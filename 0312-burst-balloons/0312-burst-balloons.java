class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] newNums = new int[n + 2];
        newNums[0] = 1;
        newNums[n + 1] = 1;
        System.arraycopy(nums, 0, newNums, 1, n);
        int[][] dp = new int[n + 2][n + 2];
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n; j++) {
                if (i > j)
                    continue;
                int maxi = Integer.MIN_VALUE;
                for (int ind = i; ind <= j; ind++) {
                    int coins = newNums[i - 1] * newNums[ind] * newNums[j + 1];
                    int remainingCoins = dp[i][ind - 1] + dp[ind + 1][j];
                    maxi = Math.max(maxi, coins + remainingCoins);
                }
                dp[i][j] = maxi;
            }
        }
        return dp[1][n];
    }
}
