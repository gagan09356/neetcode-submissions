class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < tokens.length; i++){
            String c = tokens[i];
            if(c.equals("+")){
                int val1 = st.pop();
                int val2 = st.pop();
                st.push(val1+val2);
            }else if(c.equals("-")){
                int val1 = st.pop();
                int val2 = st.pop();
                st.push(val2-val1);
            }else if(c.equals("*")){
                int val1 = st.pop();
                int val2 = st.pop();
                st.push(val1*val2);
            }else if(c.equals("/")){
                int val1 = st.pop();
                int val2 = st.pop();
                st.push(val2/val1);
            }else{
                st.push(Integer.parseInt(c));
            }
        }
        return st.pop();
    }
}
