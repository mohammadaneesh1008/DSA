class Solution {
    public long subArrayRanges(int[] nums) {
        long ans=0;
        for(int i=0;i<nums.length;i++){
            int mx=Integer.MIN_VALUE;
            int mn=Integer.MAX_VALUE;
            for(int j=i;j<nums.length;j++){
                mx=Math.max(mx,nums[j]);
                mn=Math.min(mn,nums[j]);
                ans+=(mx-mn);
            }
        }
        return ans;
    }
}