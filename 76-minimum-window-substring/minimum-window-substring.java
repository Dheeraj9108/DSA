class Solution {
    public String minWindow(String s, String t) {
        int fre[] = new int[128];
        int cnt = t.length();
        for (int i = 0; i < t.length(); i++) {
            fre[t.charAt(i)]++;
        }
        int i = 0;
        int j = 0;
        int maxLen = Integer.MAX_VALUE;
        String ans = "";
        while (j < s.length()) {
            if (fre[s.charAt(j)] > 0) {
                cnt--;
            }
            fre[s.charAt(j)]--;

            while(cnt == 0) {
                if(j-i+1 < maxLen) {
                    ans = s.substring(i,j+1);
                    maxLen = j-i+1;
                }
                fre[s.charAt(i)]++;
                if(fre[s.charAt(i)] > 0) cnt++;
                i++;
            }
            j++;
        }
        return ans;
    }
}