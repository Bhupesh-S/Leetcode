class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        st.push(s.charAt(0));
        for(int i=1;i<s.length();i++){
            char ch=s.charAt(i);
            if(!st.isEmpty()){
                char c=st.peek();
                if(Math.abs(c-ch)==1 || (c=='z' && ch=='a') || (c=='a' && ch=='z')){
                    st.pop();
                    continue;
                }
            }
            st.push(ch);
        }
        StringBuilder sb=new StringBuilder();
        for(char a:st)
            sb.append(a);
        return sb.toString();

    }
}