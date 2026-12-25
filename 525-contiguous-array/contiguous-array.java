class Solution {
    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,-1);
        int sum = 0;
        int ans = 0;
        for(int i = 0 ;i<nums.length;i++){
            int num = nums[i];
            sum+= (num == 0 ? -1 : 1);
            if(map.containsKey(sum)) {
                ans = Math.max(ans, i - map.get(sum));
            } else {
                map.put(sum,i);
            }
        }
        return ans;
    }
}

// 0, 1,1,1,1,1,0,0,0,0,1,1,1,0,0,0
// -1,0,1,2,3,4,3,2,1,0,1,2,3,2,1,0

// 0, 0, 1,1,1,1,1,0,0,0,0
//   -1,0,1,2,3,4,3,2,1,0