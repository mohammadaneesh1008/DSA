class Solution {
    public int thirdMax(int[] nums) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int x : nums){
            if(!pq.contains(x)) pq.add(x);
        }
        if(pq.size()<3){
            while(pq.size()>1) pq.remove();
            return pq.peek();
        }
        while(pq.size()>3) pq.remove();
        return pq.peek();   
    }
}