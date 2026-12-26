class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        for(int i=0;i<bulbs.size()-1;i++){
            if(bulbs.get(i)==bulbs.get(i+1)){
                bulbs.set(i,0);
                bulbs.set(i+1,0);
            }
        }
        bulbs.removeAll(Collections.singleton(0));
        return bulbs;
    }
}