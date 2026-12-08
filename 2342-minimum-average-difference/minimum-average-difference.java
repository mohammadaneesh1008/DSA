class Solution {
    public int minimumAverageDifference(int[] nums) {
        long l=0;
        long r=0;
        for(int x : nums) r+=x;
        if(nums.length<=1) return 0;
        int mindex=Integer.MAX_VALUE;
        long mavg=Long.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            l+=nums[i];
            long left=l/(i+1);
            long right=0;
            if(i<nums.length-1){
                right=((r-l)/(nums.length-i-1));
            }
            long d=Math.abs(left-right);
            if(d<mavg){
                mavg=d;
                mindex=i;
            }
        }
        return mindex;
    }
}