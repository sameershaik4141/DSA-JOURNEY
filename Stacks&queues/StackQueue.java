
class StackQueue {

    private Stack<Integer> st = new Stack<>();

    public void push(int B) {
        recur(st, B);

    }

    public int pop() {
        if (st.isEmpty()) {
            return -1;
        }
        return st.pop();
    }

    public void recur(Stack<Integer> st, int element) {
        if (st.isEmpty()) {
            st.push(element);
            return;
        }
        int top = st.pop();
        recur(st, element);
        st.push(top);
    }
}
