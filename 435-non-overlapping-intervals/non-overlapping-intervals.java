class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b)->{
            if(a[1] == b[1]) return Integer.compare(a[0],b[0]);
            return Integer.compare(a[1],b[1]);
        });
        int prevEnd = Integer.MIN_VALUE;
        int rem = 0;
        int i = 0;
        int n = intervals.length;
        while(i < n){
            if(intervals[i][0] < prevEnd) rem++;
            else prevEnd = intervals[i][1];
            i++;
        }
        return rem;
    }
}