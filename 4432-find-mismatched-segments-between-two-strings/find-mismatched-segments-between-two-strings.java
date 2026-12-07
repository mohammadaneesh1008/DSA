class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        List<List<String>> ans = new ArrayList<>();
        int i=0;
        while(i<s1.length()){
            ArrayList<String> a = new ArrayList<>();
            if(s1.charAt(i)!=s2.charAt(i)){
                int j=i;
                while(j<s1.length() && s1.charAt(j)!=s2.charAt(j)) j++;
                a.add(s1.substring(i,j));
                a.add(s2.substring(i,j));
                ans.add(a);
                i=j+1;
            }
            else i++;
        }
        return ans;
    }
}