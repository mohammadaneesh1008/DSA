class Solution {
    public int reverse(int n){
        int rev=0;
        while(n>0){
            rev=(rev*10+n%10);
            n/=10;
        }
        return rev;
    }
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int x : nums){
            set.add(x);
        }
        for(int x : set){
            if(!set.contains(reverse(x))) return x;
        }
        return -1;
    }
}