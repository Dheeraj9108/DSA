class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s2.length() < s1.length()) return false;
        int i = 0;
        int j = 0;
        int fre[] = new int[26];
        for(int k = 0;k<s1.length();k++){
            fre[s1.charAt(k) - 'a']++;
        }
        int cnt = s1.length();
        while(j < s2.length()){
            if(fre[s2.charAt(j) - 'a'] > 0) {
                cnt--;
            }
            fre[s2.charAt(j) - 'a']--;

            if((j-i+1) == s1.length()) {
                if(cnt == 0) return true;
                
                // boolean flag = true;
                // for(int k = 0;k<26;k++){
                //     if(fre[k] < 0){
                //         flag = false;
                //         break;
                //     }
                // }
                // if(flag) return true;
                fre[s2.charAt(i) - 'a']++;
                if(fre[s2.charAt(i) - 'a'] > 0) cnt++;
                i++;
            }
            j++;
        }
        return false;
    }
}