class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(char ch : s.toCharArray()){
            if((int)(ch)>=48 && (int)(ch)<=57){
                if(!pq.contains(ch-'0')) pq.add(ch-'0');
                if(pq.size()>2) pq.remove();
            }
        }
        if(pq.size()<=1) return -1;
        int a=pq.remove();
        int b=pq.remove();
        if(a==b) return -1;
        return a;
    }
}