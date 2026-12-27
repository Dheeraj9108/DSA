class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> p = new PriorityQueue<>((a,b)->{
            double be = Math.sqrt((b[0] * b[0]) + (b[1] * b[1]));
            double ae = Math.sqrt((a[0] * a[0]) + (a[1] * a[1]));

            return Double.compare(be,ae);
        });

        for(int point[]:points){
            p.add(point);
            if(p.size() > k) p.poll();
        }

        int ans[][] = new int[k][2];
        int i = 0;
        while(!p.isEmpty()){
            ans[i++] = p.poll();
        }
        return ans;
    }
}