class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(String x : arr){
            if(map.containsKey(x)) map.put(x,map.get(x)+1);
            else map.put(x,1);
        }
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])==1){
                if(k==1) return arr[i];
                else k--;
            }
        }
        return "";
    }
}