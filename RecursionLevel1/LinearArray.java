
import java.lang.reflect.Array;
import java.util.ArrayList;

public class LinearArray {

    public static void main(String[] args) {
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(3);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(4);
        list.addAll(ans);
        for (int i : list) {
            System.out.println(i);
        }
    }

    public static ArrayList<Integer> searchElements(int arr[], int i, ArrayList<Integer> list, int target) {

        if (i == arr.length) {
            return list;
        }

        return searchElements(arr, i + 1, list, target);

    }

    public static ArrayList<Integer> searchElements2(int arr[], int i, int target) {
        ArrayList<Integer> list = new ArrayList<>();
        if (i == arr.length) {
            return list;
        }
        if (arr[i] == target) {
            list.add(i);
        }
        ArrayList<Integer> ans = searchElements2(arr, i + 1, target);
        list.addAll(ans);
        return list;
    }

    public static ArrayList<Integer> searchElements3(int arr[], int i, int target) {
        ArrayList<Integer> list = new ArrayList<>();
        if (i == arr.length) {
            return list;
        }

        ArrayList<Integer> ans = searchElements3(arr, i + 1, target);
        if (arr[i] == target) {
            ans.add(i);
        }
        return ans;

    }
}
