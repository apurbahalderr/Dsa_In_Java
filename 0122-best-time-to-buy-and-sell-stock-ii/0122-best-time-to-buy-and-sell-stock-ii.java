class Solution {
    private int func(int[] arr, int n) {
        int[] ahead = new int[2];
        int[] cur = new int[2];
        ahead[0] = ahead[1] = 0;
        int profit = 0;
        for (int ind = n - 1; ind >= 0; ind--) {
            for (int buy = 0; buy <= 1; buy++) {
                if (buy == 1) { 
                    profit = Math.max(0 + ahead[1], (-1)*arr[ind] + ahead[0]);
                }
                if (buy == 0) { 
                    profit = Math.max(0 + ahead[0], arr[ind] + ahead[1]);
                }
                cur[buy] = profit;
            }
            ahead = cur.clone();
        }
        return cur[1];
    }
    public int maxProfit(int[] arr) {
        return func(arr, arr.length);
    }
}