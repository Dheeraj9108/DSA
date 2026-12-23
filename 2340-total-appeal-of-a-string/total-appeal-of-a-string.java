class Solution {
    public long appealSum(String s) {
        int pos[] = new int[26];
        Arrays.fill(pos, -1);
        long ans = 0;
        int n = s.length();
        for(int i = 0;i<n;i++){
            ans += (long)(i - pos[s.charAt(i) - 'a']) * (n - i);
            pos[s.charAt(i) - 'a'] = i;
        }  
        return ans;     
    }
}