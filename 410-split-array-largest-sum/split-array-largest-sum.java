class Solution {
    int n;
    int dp[][];
    private int solve(int[] pre, int k, int idx) {
        if(k == 0) {
            return pre[n-1] - (idx == 0 ? 0 :pre[idx-1]);
        }

        if(dp[idx][k] != -1) return dp[idx][k];

        int min = Integer.MAX_VALUE;
        for (int i = idx; i < n - k; i++) {
            min = Math.min(min, Math.max(pre[i] - (idx == 0 ? 0 : pre[idx - 1]), solve(pre, k - 1, i + 1)));
        }

        return dp[idx][k] = min;
        // return min;
    }

    public int splitArray(int[] nums, int k) {
        n = nums.length;
        int pre[] = new int[n];
        pre[0] = nums[0];
        dp = new int[n+1][k+1];
        for(int row[] : dp) Arrays.fill(row,-1);
        for (int i = 1; i < n; i++) {
            pre[i] = pre[i - 1] + nums[i];
        }
        return solve(pre, k - 1, 0);
    }
}