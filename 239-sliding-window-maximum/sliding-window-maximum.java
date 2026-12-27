class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> deq = new ArrayDeque<>();
        int right = 0;
        int n = nums.length;
        int ans[] = new int[n-k+1];
        int l = 0;
        while (right < n) {
            while(!deq.isEmpty() && deq.peekFirst() <= (right - k)) deq.pollFirst();

            while(!deq.isEmpty() && nums[deq.peekLast()] <= nums[right]) deq.pollLast();

            deq.offerLast(right);

            if(right >= k-1) ans[l++] = nums[deq.peekFirst()];
            right++;
        }
        return ans;
    }
}