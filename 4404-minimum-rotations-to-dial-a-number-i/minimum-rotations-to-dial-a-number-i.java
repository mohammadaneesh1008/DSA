class Solution {
    public int minRotations(String s) {
        int ans = Math.min(Math.abs(0-(s.charAt(0)-'0')),10-(s.charAt(0)-'0'));
        for(int i=0;i<s.length()-1;i++){
            int d = Math.abs(s.charAt(i)-s.charAt(i+1));
            ans += Math.min(d,10-d);
        }
        return ans;
    }
}