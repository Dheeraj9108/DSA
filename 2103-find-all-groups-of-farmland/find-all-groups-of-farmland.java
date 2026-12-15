class Solution {
    int m;
    int n;
    public void dfs(int i, int j, int temp[], int land[][]){
        if(i >=m || j >=n || land[i][j] != 1 ) return ;

        land[i][j] = 0;

        temp[2] = Math.max(temp[2], i);
        temp[3] = Math.max(temp[3], j);

        dfs(i+1,j,temp,land);
        dfs(i,j+1,temp,land);
    }
    public int[][] findFarmland(int[][] land) {
        List<int[]> res = new ArrayList<>();

        m = land.length;
        n = land[0].length;

        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                if(land[i][j] == 1) {
                    int temp[] = new int[4];
                    temp[0] = i;
                    temp[1] = j;
                    dfs(i,j,temp, land);
                    res.add(temp);
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}