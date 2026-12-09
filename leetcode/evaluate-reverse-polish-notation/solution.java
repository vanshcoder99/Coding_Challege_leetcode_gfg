class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<tokens.length;i++)
        {
            String ch=tokens[i];
            if(ch.equals("+"))
            {
                int v1=st.pop();
                int v2=st.pop();
                st.push(v1+v2);
            }
            else if(ch.equals("*"))
            {
                int v1=st.pop();
                int v2=st.pop();
                st.push(v1*v2);
            }
            else if(ch.equals("-"))
            {
                int v1=st.pop();
                int v2=st.pop();
                st.push(v2-v1);
               
            }
            else if(ch.equals("/"))
            {
                int v1=st.pop();
                int v2=st.pop();
                    st.push(v2/v1);
            }
            else
            {
                st.push(Integer.parseInt(ch));
            }
        }
        return st.pop();
    }
}