class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> h = new ArrayDeque<>();
        Deque<Integer> l = new ArrayDeque<>();
        int n = nums.length;
        int left = 0;
        int max = 0;
        for (int i = 0; i < n; i++) {
            while(!h.isEmpty() && h.peekLast() < nums[i]) h.pollLast();
            h.offerLast(nums[i]);

            while(!l.isEmpty() && l.peekLast() > nums[i]) l.pollLast();
            l.offerLast(nums[i]);

            while(h.peekFirst() - l.peekFirst() > limit) {
                if(nums[left] == h.peekFirst()) h.pollFirst();
                if(nums[left] == l.peekFirst()) l.pollFirst();
                left++;
            }

            max = Math.max(max, i-left+1);
        }
        return max;
    }
}