class Solution {
    int n;
    long dp[][];

    private long solve(long[] pn, long pc[], int r, int l, int k) {
        if (r == n - 1) {
            return pn[r] * (pc[r] - (l - 1 < 0 ? 0 : pc[l - 1])) + k * (pc[n - 1] - (l - 1 < 0 ? 0 : pc[l - 1]));
        }

        if (dp[r][l] != -1) return dp[r][l];

        long div = pn[r] * (pc[r] - (l - 1 < 0 ? 0 : pc[l - 1])) + k * (pc[n - 1] - (l - 1 < 0 ? 0 : pc[l - 1]))
                + solve(pn, pc, r + 1, r + 1, k);
        long notdiv = solve(pn, pc, r + 1, l, k);

        return dp[r][l] = Math.min(div, notdiv);
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        n = nums.length;
        long pn[] = new long[n];
        long pc[] = new long[n];
        dp = new long[n + 1][n + 1];
        for (long a[] : dp) {
            Arrays.fill(a, -1);
        }
        pn[0] = nums[0];
        pc[0] = cost[0];
        for (int i = 1; i < n; i++) {
            pn[i] = pn[i - 1] + nums[i];
            pc[i] = pc[i - 1] + cost[i];
        }

        return solve(pn, pc, 0, 0, k);
    }
}