class Solution {
    private int func(int[] arr, int n, int fee) {
        int[] ahead = new int[2];
        int[] cur = new int[2];
        for (int ind = n - 1; ind >= 0; ind--) {
            for (int buy = 0; buy <= 1; buy++) {
                if (buy == 0) {
                    cur[buy] = Math.max(0 + ahead[0],(-1)*arr[ind] + ahead[1]);
                }
                if (buy == 1) {
                    cur[buy] = Math.max(0 + ahead[1],arr[ind]-fee + ahead[0]);
                }
            }
            ahead = cur;
        }
        return cur[0];
    }
    public int maxProfit(int[] arr, int fee) {
        return func(arr, arr.length, fee);
    }
}