
import java.lang.reflect.Array;
import java.util.ArrayList;

public class MaxHeap<T extends Comparable<T>> {

    private ArrayList<T> list;

    public MaxHeap() {
        list = new ArrayList<>();
    }

    private void swap(int first, int second) {
        T temp = list.get(first);
        list.set(first, list.get(second));
        list.set(second, temp);
    }

    private int left(int index) {
        return (2 * index) + 1;
    }

    private int right(int index) {
        return (2 * index) + 2;
    }

    private int parent(int index) {
        return (index - 1) / 2;
    }

    public void insert(T value) {
        list.add(value);
        upHeap(list.size() - 1);
    }

    private void upHeap(int index) {
        if (index == 0) {
            return;
        }
        int p = parent(index);
        if (list.get(index).compareTo(list.get(p)) > 0) {
            swap(index, p);
            upHeap(p);
        }
    }
    public T peek(){
      return list.get(0);
    }
    public T remove() throws Exception {
        if (list.isEmpty()) {
            throw new Exception("list is empty");
        }
        T temp = list.get(0);
        T last = list.remove(list.size() - 1);
        if (!list.isEmpty()) {
            list.set(0, last);
            downHeap(0);
        }
        return temp;
    }

    public void downHeap(int index) {
        int max = index;
        int left = left(index);
        int right = right(index);
        if (left < list.size() && list.get(max).compareTo(list.get(left)) < 0) {
            max = left;
        }
        if (right < list.size() && list.get(max).compareTo(list.get(right)) < 0) {
            max = right;
        }
        if (max != index) {
            swap(max, index);
            downHeap(max);
        }
    }

    public ArrayList<T> sort() throws Exception {
        ArrayList<T> data = new ArrayList<>();
        while (!list.isEmpty()) {
            data.add(this.remove());
        }
        return data;
    }
}
