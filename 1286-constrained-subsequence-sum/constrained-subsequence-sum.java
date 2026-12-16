class Solution {
    public int constrainedSubsetSum(int[] nums, int k) {
        int n = nums.length;
        int dp[] = new int[n+1];
        dp[0] = 0;
        int max = Integer.MIN_VALUE;
        Deque<Integer> dq = new ArrayDeque<>();
        dq.offerLast(0);
        for(int i = 1;i<=n;i++){
            while(!dq.isEmpty() && dq.peekFirst() < i-k) dq.pollFirst();

            dp[i] = nums[i-1] + (dp[dq.peekFirst()] < 0 ? 0 : dp[dq.peekFirst()]);
            max = Math.max(max, dp[i]);

            while(!dq.isEmpty() && dp[dq.peekLast()] <= dp[i]) dq.pollLast();

            dq.offerLast(i);
        }

        return max;
    }
}