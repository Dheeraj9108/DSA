class Solution {

    private boolean isPossible(int[] nums, int k, int mid) {
        int need = 1;
        int sum = 0;
        for(int num : nums){
            sum+=num;
            if(sum > mid) {
                sum = num;
                need++;
            }
        }

        return need <= k;
    }
    public int splitArray(int[] nums, int k) {
        int left = 0;
        int right = 0;
        for(int num : nums){
            right+=num;
            left = Math.max(left, num);
        }
        int ans = 0;
        while(left <= right) {
            int mid = left + (right - left)/2;
            if(isPossible(nums, k, mid)){
                ans = mid;
                right = mid -1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }
}