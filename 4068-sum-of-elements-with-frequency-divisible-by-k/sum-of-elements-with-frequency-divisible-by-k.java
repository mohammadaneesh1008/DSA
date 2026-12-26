class Solution {
    public int sumDivisibleByK(int[] nums, int k) {
       int[] arr = new int[101];
       for(int x : nums) arr[x]++;
       int ans=0;
       for(int i=0;i<101;i++){
        if(arr[i]%k==0)  ans+=i*arr[i];
       }
       return ans;
    }
}