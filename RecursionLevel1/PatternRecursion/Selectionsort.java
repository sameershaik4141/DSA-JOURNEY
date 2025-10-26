
import java.lang.reflect.Array;
import java.util.Arrays;

public class Selectionsort {

    public static void main(String[] args) {
        int arr[] = {2, 4, 4, 2, 1};
        findSelection(arr, arr.length, 0, 0);
        System.out.println(Arrays.toString(arr));
    }

    public static void findSelection(int arr[], int row, int col, int maxindex) {
        if (row == 0) {
            return;
        }
        if (col < row) {
            if (arr[col] > arr[maxindex]) {
                maxindex = col;
            }
            findSelection(arr, row, col + 1, maxindex);
        } else {
            int temp = arr[maxindex];
            arr[maxindex] = arr[row - 1];
            arr[row - 1] = temp;
            findSelection(arr, row - 1, 0, 0);
        }
    }
}
