class Solution {
    public int minDeletion(String s, int k) {
       Map<Character,Integer> map = new HashMap<>();
       for(char ch : s.toCharArray()){
        if(map.containsKey(ch)) map.put(ch,map.get(ch)+1);
        else map.put(ch,1);
       }
       if(map.size()<=k) return 0;
       int i=0;
       int[] arr = new int[map.size()];
       for(int x : map.values()){
        arr[i++]=x;
       }
       Arrays.sort(arr);
       i=0;
       int ans=0;
       while(i<arr.length-k){
        ans+=arr[i++];
       }
       return ans;
    }
}