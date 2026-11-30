class MyQueue {
    Stack<Integer>st= new Stack<>();
    Stack<Integer>si= new Stack<>();

    public MyQueue() {
        
    }
    
    public void push(int x) {
        st.push(x);
        
    }
    
    public int pop() {
        shift();
        return si.pop();
        
    }
    
    public int peek() {
        shift();
        return si.peek();

        
    }
    
    public boolean empty() {
        return st.isEmpty()&&si.isEmpty();
        
    }
    private void shift(){
        if(si.isEmpty()){
        while(!st.isEmpty()){
            si.push(st.pop());
        }}
    }

}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */