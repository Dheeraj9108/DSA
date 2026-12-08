class Solution {
    public boolean isPossible(int size, int days, int[] weight) {
        int n = weight.length;
        int sum = 0;
        int need = 1;
        for(int i = 0;i<n;i++){
            if(sum + weight[i] > size) {
                sum = 0;
                need++;
            }
            sum+=weight[i];
        }
        return need <= days;
    }

    public int shipWithinDays(int[] weights, int days) {
        int left = 0;
        int right = 0;

        for(int w : weights){
            right+=w;
            left = Math.max(left, w);
        }

        while(left < right) {
            int mid = left + (right - left) / 2;
            if(isPossible(mid, days, weights)) {
                right = mid;
            } else {
                left = mid+1;
            }
        }

        return left;
    }
}