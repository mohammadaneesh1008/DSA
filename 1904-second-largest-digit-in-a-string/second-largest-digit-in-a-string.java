class Solution {
    public int secondHighest(String s) {
        int[] arr = new int[10];
        for(char ch : s.toCharArray()){
            if((int)(ch)>=48 && (int)(ch)<=57) arr[ch-'0']++;
        }
        int i=9;
        while(i>=0 && arr[i]==0) i--;
        if(i==-1) return i;
        int j=i-1;
        while(j>=0 && arr[j]==0) j--;
        return j;
    }
}