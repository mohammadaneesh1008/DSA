class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int i=0,ans=100001;
        while(i<=nums.length-k){
            int mn=100001,mx=0;
            int j=i;
            while(j<i+k){
                mn=Math.min(mn,nums[j]);
                mx=Math.max(mx,nums[j++]);
            }
            ans=Math.min(ans,mx-mn);
            i++;
        }
        return ans;
    }
}