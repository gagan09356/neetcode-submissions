class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        Stack<Integer> st = new Stack<>();
        int[] ret = new int[n];
        for(int i = n-1 ; i >= 0; i--){
            if(st.size() != 0){
                while(st.size() != 0 && temperatures[st.peek()] <= temperatures[i]){
                    st.pop();
                }
            }
            if(st.size() == 0) ret[i] = 0;
            else ret[i] = st.peek() - i;
            st.push(i);
        }
        return ret;
    }
}
