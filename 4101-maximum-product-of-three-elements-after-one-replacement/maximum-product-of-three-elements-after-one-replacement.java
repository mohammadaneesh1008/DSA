class Solution {
    public long maxProduct(int[] nums) {
        long ans1=1;
        long ans2=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0) nums[i]=(-nums[i]);
        }
        Arrays.sort(nums);
        ans2*=(long)(nums[nums.length-1]);
        ans2*=(long)(nums[nums.length-2]);
        long ans=(ans1*ans2);
        if(ans>=0){
           ans=ans*100000;
        }
        else{
             ans=ans*(-100000);
        }
        return ans;
    }
}