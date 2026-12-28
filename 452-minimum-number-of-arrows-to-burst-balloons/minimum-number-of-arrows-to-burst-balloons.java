class Solution {
    public int findMinArrowShots(int[][] points) {
        int n = points.length;
        Arrays.sort(points, (a,b)->Integer.compare(a[0],b[0]));
        int prevEnd = points[0][1];
        int ans = 0;
        for(int i = 1;i<n;i++){
            if(points[i][0] <= prevEnd) {
                prevEnd = Math.min(points[i][1], prevEnd);
            } else {
                ans++;
                prevEnd = points[i][1];
            }
        }
        ans++;
        return ans;
    }
}