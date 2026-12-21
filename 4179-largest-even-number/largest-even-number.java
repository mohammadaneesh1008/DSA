class Solution {
    public String largestEven(String s) {
        if(s.charAt(s.length()-1)=='2') return s;
        else{
            int i=s.length()-1;
            while(i>=0 && s.charAt(i)=='1') i--;
            return s.substring(0,i+1);
        }
    }
}