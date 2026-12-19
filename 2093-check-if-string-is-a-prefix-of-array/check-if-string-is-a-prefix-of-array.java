class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int k = 0;
        for(int i = 0;i<words.length;i++){
            if(k>=s.length()) return true;
            for(int j = 0;j<words[i].length();j++){
                if(k>=s.length()) return false;
                if(s.charAt(k)!=words[i].charAt(j)) return false;
                k++;
            }
        }
        return k>=s.length();
    }
}