class MinStack {
    Stack<Long> st;
    long min;
    public MinStack() {
        st = new Stack<>();
        min = Long.MAX_VALUE;
    }
    
    public void push(int val) {
        long value = val;
        if(st.isEmpty()){
            st.push(value);
            min = value;
            return;
        }
        if(value>min) st.push(value);
        else{
            long newval = 2*value - min;
            st.push(newval);
            min = value;
        }

    }
    
    public void pop() {
        if(st.isEmpty()) return;
        long newval = st.pop();
        if(newval<min){
            min = 2*min - newval;
        }
    }
    
    public int top() {
        if(st.isEmpty()) return -1;
        long x = st.peek();
        if(x<min) return (int)min;
        return (int)x;
    }
    
    public int getMin() {
        if(st.isEmpty()) return -1;
        return (int)min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */