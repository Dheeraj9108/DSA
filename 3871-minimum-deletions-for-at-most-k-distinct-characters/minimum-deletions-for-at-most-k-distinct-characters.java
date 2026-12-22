class Solution {
    public int minDeletion(String s, int k) {
        int fre[] = new int[26];
        int cnt = 0;
        for(int i = 0;i<s.length();i++){
            if(fre[s.charAt(i) - 'a'] == 0) cnt++;
            fre[s.charAt(i) - 'a']++;
        }
        Arrays.sort(fre);
        int del = 0;
        for(int f : fre){
            if(f != 0) {
                del+=f;
                cnt--;
            }

            if(cnt <= k) break;
        }

        return del;
    }
}