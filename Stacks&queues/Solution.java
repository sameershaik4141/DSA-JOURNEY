class Solution {
    Stack<Integer> st;
    Stack<Integer> minSt;
    public Solution() {
        st=new Stack();
        minSt=new Stack();
    }

    // Add an element to the top of Stack
    public void push(int x) {
        st.push(x);
        if(minSt.isEmpty() || x<=minSt.peek()){
            minSt.push(x);
        }
        
    }

    // Remove the top element from the Stack
    public void pop() {
        if(st.isEmpty()){
            return;
        }
        int removed=st.pop();
        if(!minSt.isEmpty() && removed==minSt.peek()){
            minSt.pop();
        }
    }

    // Returns top element of the Stack
        
    public int peek() {
        if(st.isEmpty()){
            return -1;
        }
        return st.peek();
    }

        
    // Finds minimum element of Stack
    public int getMin() {
        if(minSt.isEmpty()){
            return -1;
        }
        return minSt.peek();
    }
}