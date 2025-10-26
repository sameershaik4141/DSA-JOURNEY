
import java.sql.Array;
import java.util.Arrays;

public class MergeSort {

    public static void main(String[] args) {
        int arr[] = {5, 4, 3, 2, 1};
        /*  mergeInPlace(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr)); */
        mergeforPract(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr)
        );

    }

    public static void mergeInPlace(int arr[], int start, int end) {
        if (start == end) {
            return;
        }
        int mid = (start + end) / 2;
        mergeInPlace(arr, start, mid);
        mergeInPlace(arr, mid + 1, end);
        merge(arr, start, mid, end);
    }

    public static void merge(int arr[], int start, int mid, int end) {
        int mix[] = new int[end - start + 1];
        int i = start;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= end) {
            if (arr[i] < arr[j]) {
                mix[k++] = arr[i++];
            } else {
                mix[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            mix[k++] = arr[i++];
        }
        while (j <= end) {
            mix[k++] = arr[j++];
        }
        for (int l = 0; l < mix.length; l++) {
            arr[start + l] = mix[l];
        }
    }

    public static void mergeforPract(int arr[], int start, int end) {
        if (start == end) {
            return;
        }
        int mid = start + (end - start) / 2;
        mergeforPract(arr, start, mid);
        mergeforPract(arr, mid + 1, end);
        merging(arr, start, mid, end);
    }

    public static void merging(int arr[], int start, int mid, int end) {
        int mix[] = new int[end - start + 1];
        int i = start;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= end) {
            if (arr[i] < arr[j]) {
                mix[k++] = arr[i++];
            } else {
                mix[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            mix[k++] = arr[i++];
        }
        while (j <= end) {
            mix[k++] = arr[j++];
        }
        for (int l = 0; l < mix.length; l++) {
            arr[start + l] = mix[l];
        }
    }
}
