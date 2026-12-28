class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int temp[] = new int[n+1];
        for(int i = 0;i<n;i++){
            int v = lights[i];
            if(v == 0) continue;
            int left = Math.max(0, i-v);
            int right = Math.min(n,i+v+1);
            temp[left]++;
            temp[right]--;
        }

        for(int i = 1;i <=n;i++){
            temp[i] += temp[i-1];
        }

        int i = 0;
        int ans = 0;
        while(i < n){
            int j = i;
            int cnt = 0;
            while(j < n && temp[j] == 0){
                j++;
            } 
            if(j!=i){
                ans+=(j-i+3-1)/3;
                i = j;
            } else i++;
        }
        return ans;
    }
}