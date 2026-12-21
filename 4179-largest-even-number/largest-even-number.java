class Solution {
    public String largestEven(String s) {
        int index=s.lastIndexOf('2');
        return index==-1?"":s.substring(0,index+1);
    }
}