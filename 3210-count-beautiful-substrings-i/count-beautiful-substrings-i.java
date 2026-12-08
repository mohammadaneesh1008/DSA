class Solution {
    public boolean vowel(char ch){
        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') return true;
        return false;
    }
    public int beautifulSubstrings(String s, int k) {
        int ans=0;
        for(int i=0;i<s.length();i++){
            int v=0;
            int c=0;
            if(vowel(s.charAt(i))) v++;
            else c++;
            for(int j=i+1;j<s.length();j++){
                if(vowel(s.charAt(j))) v++;
                else c++;
                if(v==c && (v*c)%k==0) ans++;
            }
        }
        return ans;
    }
}