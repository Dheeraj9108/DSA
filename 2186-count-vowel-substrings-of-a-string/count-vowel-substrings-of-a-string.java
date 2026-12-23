class Solution {
    public int countVowelSubstrings(String word) {
        int n = word.length();
        int ans = 0;
        for(int i = 0;i<n;i++){
            int vis[] = new int[26];
            int cnt = 0; 
            for(int j = i;j<n;j++){
                if(word.charAt(j) == 'a' || word.charAt(j) == 'e' || word.charAt(j) == 'i' || word.charAt(j) == 'o' || word.charAt(j) == 'u') {
                    if(vis[word.charAt(j) - 'a'] == 0 ) {
                        vis[word.charAt(j) - 'a']++;
                        cnt++;
                    }
                } else {
                    break;
                }

                if(cnt == 5) ans++;
            }
        }
        return ans;
    }
}