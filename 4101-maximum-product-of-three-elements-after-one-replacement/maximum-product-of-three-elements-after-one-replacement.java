class Solution {
    public long maxProduct(int[] nums) {
        long mx=Long.MIN_VALUE;
        long smx=Long.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(Math.abs(nums[i])>mx){
                smx=mx;
                mx=Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i])>smx) smx=Math.abs(nums[i]);
        }
        return mx*smx*100000;
    }
}