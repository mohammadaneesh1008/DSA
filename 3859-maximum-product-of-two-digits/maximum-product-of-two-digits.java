class Solution {
    public int maxProduct(int n) {
        int mx=Integer.MIN_VALUE;
        int smx=Integer.MIN_VALUE;
        while(n>0){
            if((n%10)>mx){
                smx=mx;
                mx=(n%10);
            }
            else if((n%10)>smx) smx=n%10;
            n/=10;
        }
        return mx*smx;
    }
}