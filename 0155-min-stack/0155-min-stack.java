class MinStack {
    Stack<Long>st;
    long minVal;

    public MinStack() {
        st= new Stack<>();

        
    }
    
    public void push(int value) {
        long x= value;
        if(st.isEmpty()){
            st.push(x);
            minVal=x;
        }
        else if(x>=minVal){
            st.push(x);
        }
        else{
            st.push(2*x-minVal);
            minVal=x;
        }
        
       
        
    }
    
    public void pop() {
        if(st.peek()<minVal){
            minVal=2*minVal-st.peek();
        }
        st.pop();
      
    }
    
    public int top() {
        if(st.peek()<minVal){
            return (int) minVal;
        }
        return st.peek().intValue();
       
        
    }
    
    public int getMin() {
        return (int)minVal;
      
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