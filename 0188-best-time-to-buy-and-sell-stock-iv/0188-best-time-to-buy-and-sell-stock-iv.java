class Solution {
    private int func(int[] arr, int n, int k) {
        int[][] ahead = new int[2][k+1];
        int[][] cur = new int[2][k+1];

        for (int ind = n - 1; ind >= 0; ind--) {
            for (int buy = 0; buy <= 1; buy++) {
                for (int cap = 1; cap <= k; cap++) {
                    if (buy == 0) {
                        cur[buy][cap] = Math.max(0 + ahead[0][cap],
                                                 (-1)*arr[ind] + ahead[1][cap]);
                    }
                    if (buy == 1) {
                        cur[buy][cap] = Math.max(0 + ahead[1][cap],
                                                 arr[ind] + ahead[0][cap - 1]);
                    }
                }
            }
            ahead = cur;
        }
        return ahead[0][k];
    }
    public int maxProfit(int k, int[] arr) {
        return func(arr, arr.length, k);
    }
}