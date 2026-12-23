class Solution {
    private boolean isPossible(int[] weights, int days, int k) {
        int need = 1;
        int sum = 0;
        for(int w : weights){
            sum+=w;
            if(sum > k) {
                sum = w;
                need++;
            }
        }

        return need <= days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int sum = 0;
        int n = weights.length;
        int max = Integer.MIN_VALUE;
        for(int i = 0;i<n;i++){
            sum+=weights[i];
            max = Math.max(max, weights[i]);
        }
        int left = max;
        int right = sum;
        int ans = 0;
        while(left <= right){
            int mid = left + (right - left)/2;
            if(isPossible(weights, days, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}