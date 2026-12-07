class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        int[] ind = new int[numCourses];
        for(int e[] : prerequisites){
            int c = e[0];
            int p = e[1];

            map.computeIfAbsent(p , k->new ArrayList<>()).add(c);
            ind[c]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0;i<numCourses;i++){
            if(ind[i] == 0) q.offer(i);
        }

        int processed = 0;
        while(!q.isEmpty()){
            processed++;
            int c = q.poll();

            for(int nei : map.getOrDefault(c, new ArrayList<>())) {
                ind[nei]--;
                if(ind[nei] == 0) {
                    q.offer(nei);
                }
            } 
        }

        return processed == numCourses;
    }
}