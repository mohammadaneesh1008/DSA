class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        st.push(s.charAt(0));
        for(int i=1;i<s.length();i++){
            int a=(int)(s.charAt(i));
            if(!st.isEmpty()){
                if(a==((int)(st.peek())+1) || ((int)(st.peek()))==(a+1) || (s.charAt(i)=='a' && st.peek()=='z') || (s.charAt(i)=='z' && st.peek()=='a')){
                st.pop();
            }
            else st.push(s.charAt(i));
            }
            else st.push(s.charAt(i));
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}