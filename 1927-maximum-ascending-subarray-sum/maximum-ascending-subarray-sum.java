class Solution {
    public int maxAscendingSum(int[] nums) {
        int ans=Integer.MIN_VALUE;
        if(nums.length<=1) return nums[0];
        for(int i=0;i<nums.length-1;i++){
            int sum=nums[i];
            for(int j=i+1;j<nums.length;j++){
                if(nums[j]>nums[j-1]) sum+=nums[j];
                else break;
            }
            ans=Math.max(ans,sum);
        }
        return ans;
    }
}