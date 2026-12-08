class MinStack {
    Stack<Integer> st;
    Stack<Integer> minst;

    public MinStack() {
        st = new Stack<>();
        minst = new Stack<>();
    }
    
    public void push(int val) {
        if(minst.size() > 0 ){
            int minVal = minst.peek();
            if(minVal >= val)minst.push(val);
        }else{
            minst.push(val);
        }
        st.push(val);
    }
    
    public void pop() {
        int val = st.pop();
        if(val == minst.peek()) minst.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return minst.peek();
    }
}
