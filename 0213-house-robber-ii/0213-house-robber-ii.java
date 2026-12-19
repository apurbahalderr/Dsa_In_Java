class Solution {
    private int func(int[] nums) {
        int n = nums.length;
        int prev = nums[0];
        int prev2 = 0;
        for (int i = 1; i < n; i++) {
            int pick = nums[i];
            
            if (i > 1) {
                pick += prev2;
            }
            int nonPick = 0 + prev;
            int cur_i = Math.max(pick, nonPick);
 
            prev2 = prev;
            prev = cur_i;
        }
        return prev;
    }
    public int rob(int[] money) {
        int n = money.length;
        if (n == 0)
            return 0;
        if (n == 1)
            return money[0];
 
        int[] arr1 = new int[n - 1];
        int[] arr2 = new int[n - 1];
        for (int i = 0; i < n; i++) {
            if (i != n - 1)
                arr1[i] = money[i];
            if (i != 0)
                arr2[i - 1] = money[i];
        }
        int ans1 = func(arr1);
 
        int ans2 = func(arr2);
        return Math.max(ans1, ans2);
    }
}