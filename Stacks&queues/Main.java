
class Stack {

    private int arr[];
    private static int Default_Size;
    private int ptr = -1;

    Stack() {
        this(Default_Size);
    }

    public Stack(int size) {
        this.arr = new int[size];
    }

    public boolean push(int value) {
        if (arr.length - 1 == ptr) {
            return false;
        }
        ptr++;
        arr[ptr] = value;
        return true;
    }

    public boolean isEmpty() {
        return ptr == -1;
    }

    public int pop() throws Exception{
       if (isEmpty()) {
            throw new Exception("Stack is empty cannot get peek element");
        }
        int val = arr[ptr];
        ptr--;
        return val;
    }

    public int peek() throws Exception {
        if (isEmpty()) {
            throw new Exception("Stack is empty cannot get peek element");
        }

        return arr[ptr];
    }

    public void display() {
        if (ptr == -1) {
            System.out.println("Stack is empty");
        }
        for (int i = ptr; i >= 0; i--) {
            System.out.print(arr[i] + "  ");
        }

    }
}

public class Main {

    public static void main(String[] args) throws Exception {
        Stack st = new Stack(15);
         st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5); 

        System.out.println(st.peek());
    }
}
