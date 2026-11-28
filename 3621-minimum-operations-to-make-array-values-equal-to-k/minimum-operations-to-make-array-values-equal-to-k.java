class Solution {
    public int minOperations(int[] nums, int k) {
        boolean kExists = false;
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            if(num < k) return -1;
            if(num == k) kExists = true;
            set.add(num);
        }
        return kExists ? set.size()-1 : set.size(); 
    }
}