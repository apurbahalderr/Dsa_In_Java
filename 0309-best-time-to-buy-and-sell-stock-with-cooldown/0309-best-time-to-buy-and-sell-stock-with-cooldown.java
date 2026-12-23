class Solution {
    public int maxProfit(int[] prices) {
       int n = prices.length;
        if(n == 0) return 0;
        int hold = -prices[0];
        int sold = 0;
        int rest = 0;
        for(int i = 1; i < n; i++) {
            int prev_hold = hold;
            int prev_sold = sold;
            int prev_rest = rest;
            hold = Math.max(prev_hold, prev_rest - prices[i]);
            sold = prev_hold + prices[i];
            rest = Math.max(prev_rest, prev_sold);
        }
        return Math.max(sold, rest); 
    }
}