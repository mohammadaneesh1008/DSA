class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> on = new TreeSet<>();
        for (int x : bulbs)
            if (!on.contains(x))
                on.add(x);
            else  on.remove(x);

        return new ArrayList<>(on); 
    }
}