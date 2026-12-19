class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(String word : words){
            sb.append(word);
            if(s.contentEquals(sb)) return true;
            if(sb.length() > s.length()) return false;
        }
        return false;
    }
}