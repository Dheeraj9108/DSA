class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s2.length() < s1.length()) return false;
        int i = 0;
        int j = 0;
        int fre[] = new int[26];
        for(int k = 0;k<s1.length();k++){
            fre[s1.charAt(k) - 'a']++;
        }
        while(j < s2.length()){
            fre[s2.charAt(j) - 'a']--;

            if((j-i+1) == s1.length()) {
                boolean flag = true;
                for(int k = 0;k<26;k++){
                    if(fre[k] < 0){
                        flag = false;
                        break;
                    }
                }
                if(flag) return true;
                fre[s2.charAt(i) - 'a']++;
                i++;
            }
            j++;
        }
        return false;
    }
}