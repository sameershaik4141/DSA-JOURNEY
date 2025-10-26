
import java.lang.reflect.Array;
import java.util.Arrays;

public class Bubblesort {
    public static void main(String[] args) {
        int arr[] = { 7, 5, 4, 3, 2 };
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 1; j < n - i; j++) {
                if (arr[j] < arr[j - 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
