class Solution {
    int n = 0;
    int dp[];
    private int solve(int mask, int[] score, int[] pre){
        if(mask == (1 << n)-1) {
            return 0;
        }

        if(dp[mask] != -1) return dp[mask];
        
        int max = Integer.MIN_VALUE;    
        int pos = Integer.bitCount(mask)+1;
        for(int i = 0;i < n;i++){
            int bit = 1 << i;

            if((mask & bit) > 0) continue;

            if((mask & pre[i]) == pre[i]) {
                int newMask = mask | bit;
                int temp = (score[i] * pos) + solve(newMask, score, pre);
                max = Math.max(max,temp);
            }
        }

        // for(int i = 0;i<n;i++){
        //     if(ideg[i] == 0) {
        //         ideg[i] = -1;
        //         int newMask = mask | (1 << i);
        //         for(int n : map.getOrDefault(i, new ArrayList<>())) {
        //             ideg[n]--;
        //         }
        //         int pos = Integer.bitCount(mask)+1;
        //         int temp = (score[i] * pos) + solve(newMask,ideg,score,map);
        //         max = Math.max(max,temp);
        //         for(int n : map.getOrDefault(i, new ArrayList<>())) {
        //             ideg[n]++;
        //         }
        //         ideg[i] = 0;
        //     }
        // }
        return dp[mask] = max;
    }
    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        int pre[] = new int[n];

        for(int e[]:edges){
            int u = e[0];
            int v = e[1];
            pre[v] |= (1 << u);
        }
        dp = new int[1<<n];
        Arrays.fill(dp,-1);
        return solve(0, score, pre);
    }
}