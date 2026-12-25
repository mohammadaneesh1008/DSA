class Solution {
    public int minNumber(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        int m2=Integer.MAX_VALUE;
        int m1=Integer.MAX_VALUE;
        int mn=Integer.MAX_VALUE;
        for(int x : nums2){
            set.add(x);
            m2=Math.min(m2,x);
        }
        for(int x : nums1){
            if(set.contains(x)) mn=Math.min(mn,x);
            else m1=Math.min(m1,x);
        }
        if(mn==Integer.MAX_VALUE) return Math.min(m1*10+m2,m1+m2*10);
        return mn;
    }
}