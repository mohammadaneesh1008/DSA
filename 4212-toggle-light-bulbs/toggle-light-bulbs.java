class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        for(int x : bulbs){
            if(set.contains(x)) set.remove(x);
            else set.add(x);
        }
        for(int x : set) ans.add(x);
        Collections.sort(ans);
        return ans;
    }
}