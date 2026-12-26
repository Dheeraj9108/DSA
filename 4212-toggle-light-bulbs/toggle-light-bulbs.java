class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] temp = new boolean[101];
        for(int bulb:bulbs){
            temp[bulb] = !temp[bulb]; 
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = 0;i<101;i++){
            if(temp[i]) ans.add(i);
        }
        return ans;
    }
}