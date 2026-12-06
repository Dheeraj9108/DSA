class Solution {
    int res = -1;
    public void dfs(int []edges, boolean vis[], int cnt[], boolean[] inrec, int u ){
        if(u != -1) {
            vis[u] = true;
            inrec[u] = true;

            int v = edges[u];

            if(v != -1 && !vis[v]) {
                cnt[v] = cnt[u] + 1;
                dfs(edges, vis, cnt, inrec, v);
            } else if (v!=-1 && inrec[v]) {
                res = Math.max(res, cnt[u] - cnt[v] + 1);
            }

            inrec[u] = false;
        }
    }
    public int longestCycle(int[] edges) {
        int n = edges.length;
        boolean vis[] = new boolean[n];
        boolean inrec[] = new boolean[n];
        int cnt[] = new int[n];
        Arrays.fill(cnt,1);

        for(int i = 0;i<n;i++){
            if(!vis[i]){
                dfs(edges, vis, cnt, inrec, i);
            }
        }
        return res;
    }
}