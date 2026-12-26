class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int i = 0;
        int j = 0;
        int n = nums.length;
        int sum = 0;
        double max = Integer.MIN_VALUE;
        while(j < n) {
            sum+=nums[j];
            if(j-i+1 == k) {
                double avg = (double)sum/k;
                max = Math.max(max, avg);
                sum-=nums[i];
                i++;
            }
            j++;
        }
        return max;
    }
}