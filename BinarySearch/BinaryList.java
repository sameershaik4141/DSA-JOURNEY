
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class BinaryList {

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 5, 6, 7, 8, 9, 20, 25, 27, 28 };
        int target = 5;
        ArrayList<Integer> ans = search(arr, target);
        for (int num : ans) {
            System.out.print(num + "  ");
        }

    }

    public static ArrayList<Integer> search(int arr[], int target) {
        ArrayList<Integer> ans = new ArrayList<>();
        int start = 0;
        int end = arr.length - 1;
        int mid = 0;
        while (start <= end) {
            mid = start + ((end - start) / 2);
            if (arr[mid] == target) {
                ans.add(mid);
                start = mid + 1;
            } else if (arr[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return ans;
    }
}
