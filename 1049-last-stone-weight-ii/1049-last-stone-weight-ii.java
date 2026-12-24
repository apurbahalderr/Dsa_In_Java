class Solution {
    public int lastStoneWeightII(int[] arr) {
        int n = arr.length;
        int totSum = 0;
        for (int i = 0; i < n; i++) {
            totSum += arr[i];
        }
        boolean[] prev = new boolean[totSum + 1];
        Arrays.fill(prev, false);
         prev[0] = true;
        if (arr[0] <= totSum)
            prev[arr[0]] = true;
        for (int ind = 1; ind < n; ind++) {
            boolean[] cur = new boolean[totSum + 1];
            Arrays.fill(cur, false);
            cur[0] = true;
 
            for (int target = 1; target <= totSum; target++) {
                boolean notTaken = prev[target];
                boolean taken = false;
                if (arr[ind] <= target)
                    taken = prev[target - arr[ind]];
 
                cur[target] = notTaken || taken;
            }
            prev = cur;
        }
 
        int mini = Integer.MAX_VALUE;
        for (int i = 0; i <= totSum; i++) {
            if (prev[i]) {
                int diff = Math.abs(i - (totSum - i));
                mini = Math.min(mini, diff);
            }
        }
        return mini;
    }
}