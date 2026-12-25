class Solution {
    public int firstMissingPositive(int[] nums) {
        int j = 0;
        int n = nums.length;
        while (j < n) {                
            if (nums[j] == j + 1 || nums[j] <= 0 || nums[j] > n) {
                j++;
            } else {
                if(nums[j] == nums[nums[j]-1]) {
                    j++;
                    continue;
                }
                int temp = nums[j];
                nums[j] = nums[nums[j] - 1];
                nums[temp - 1] = temp;
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1)
                return i + 1;
        }

        return n + 1;
    }
}