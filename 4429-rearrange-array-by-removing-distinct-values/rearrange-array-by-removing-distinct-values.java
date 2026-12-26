class Solution {
    public int[] rearrangeArray(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        Set<Integer> set = new TreeSet<>();
        for(int x : nums){
            if(map.containsKey(x)) map.put(x,map.get(x)+1);
            else map.put(x,1);
        }
        for(int x : map.keySet()){
            set.add(x);
        }
        int i=0;
        while(map.size()>0){
            for(int x : set){
                if(map.containsKey(x)){
                    if(map.get(x)==1){
                        nums[i]=x;
                        i++;
                        map.remove(x);
                    }
                    else{
                        nums[i]=x;
                        i++;
                        map.put(x,map.get(x)-1);
                    }
                }
            }
        }
        return nums;
    }
}