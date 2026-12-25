class Solution {
    public int change(int amount, int[] coins) {

        long[] prev = new long[amount + 1];

        for (int i = 0; i <= amount; i++) {
            if (i % coins[0] == 0) {
                prev[i] = 1;
            }
        }

        for (int ind = 1; ind < coins.length; ind++) {

            long[] cur = new long[amount + 1];

            for (int target = 0; target <= amount; target++) {

                long notTaken = prev[target];
                long taken = 0;

                if (coins[ind] <= target) {
                    taken = cur[target - coins[ind]];
                }

                cur[target] = notTaken + taken;
            }

            prev = cur;
        }

        return (int) prev[amount];
    }
}