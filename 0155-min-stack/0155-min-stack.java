import java.util.*;
class MinStack {
    Stack<Integer> st1;
    Stack<Integer> st2;
    public MinStack() {
        st1 = new Stack<>();
        st2 = new Stack<>();
    }
    
    public void push(int value) {
        st1.push(value); 
        if (st2.isEmpty()) {
            st2.push(value);
        } else {
            st2.push(Math.min(value, st2.peek()));
        }
    }
    
    public void pop() {
        if(!st1.isEmpty()){
            st1.pop();
            st2.pop();
        }
    }
    
    public int top() {
        if(!st1.isEmpty()){
            return st1.peek();
        }else{
            return -1 ;
        }
    }
    
    public int getMin() {
        if(!st1.isEmpty()){
            return st2.peek();
        }
        return -1;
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