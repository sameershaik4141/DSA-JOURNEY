
import java.lang.reflect.Array;
import java.util.ArrayList;

public class Main2 {

    public static void main(String[] args) throws Exception {
        MaxHeap<Integer> maxHeap = new MaxHeap<>();
        maxHeap.insert(22);
        maxHeap.insert(42);
        maxHeap.insert(20);
        maxHeap.insert(40);
        maxHeap.insert(80);
        System.out.println(maxHeap.peek());
    }
}
