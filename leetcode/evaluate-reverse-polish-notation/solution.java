class Solution {
    public int evalRPN(String[] tokens) {
        int n = tokens.length;
        int ans = 0;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            String s = tokens[i];
            if(Character.isDigit(s.charAt(0)) || (s.length()>1 && Character.isDigit(s.charAt(1))) ){
                int k = Integer.parseInt(s);
                st.push(k);
            }
            else{
                int val1=1, val2=1;
                if(!st.isEmpty()) val2 = st.pop();
                if(!st.isEmpty()) val1 = st.pop();
                switch(s){
                    case "+":
                        ans = val1 + val2;
                        st.push(ans);
                        break;
                    
                    case "-":
                        ans = val1 - val2;
                        st.push(ans);
                        break;
                    
                    case "*":
                        ans = val1 * val2;
                        st.push(ans);
                        break;
                    
                    case "/":
                        ans = val1/val2;
                        st.push(ans);
                        break;
                    
                }
            }
        }
        return st.pop();
    }
}