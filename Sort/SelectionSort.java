
import java.sql.Array;
import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int arr[] = { -1, 2 };
        int max = 0;
        int n = arr.length;
        for (int i = 0; i < arr.length; i++) {
            max = findMax(arr, arr.length - i);
            swap(arr, max, n - i - 1);
        }
        System.out.println(Arrays.toString(arr));
    }

    public static int findMax(int arr[], int j) {
        int max = 0;
        for (int i = 0; i < j; i++) {
            if (arr[i] > arr[max]) {
                max = i;
            }
        }
        return max;
    }

    public static void swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
