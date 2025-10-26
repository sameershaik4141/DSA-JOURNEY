
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import javax.xml.crypto.Data;

public class CustomArrayList<T> {

    private Object[] arr;
    private static int Default_Size = 10;
    private int size = 0;

    public CustomArrayList() {
        arr = new Object[Default_Size];
    }

    public void add(T num) {
        if (isFull()) {
            resize();
        }
        arr[size] = num;
        size++;
    }

    public static void main(String[] args) {

        CustomArrayList<String> list = new CustomArrayList<>();
        list.add("sam");
        list.add("hello");
        list.add("world");
        System.out.println(list);

    }

    private boolean isFull() {
        return arr.length == size;
    }

    private void resize() {
        Object temp[] = new Object[arr.length * 2];
        for (int i = 0; i < arr.length; i++) {
            temp[i] = (arr[i]);
        }
        arr = temp;
    }

    public T remove() {
        T rem = (T) (arr[size - 1]);
        size--;
        return rem;
    }

    public void set(int idx, int value) {
        arr[idx] = value;
    }

    public int size() {
        return size;
    }

    public T get(int idx) {
        return (T) arr[idx];
    }

    @Override
    public String toString() {
        return "CustomArrayList " + Arrays.toString(arr) + ", size=" + size + "]";
    }

}
