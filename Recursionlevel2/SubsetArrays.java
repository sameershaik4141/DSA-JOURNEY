
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SubsetArrays {

    public static void main(String[] args) {
        int arr[] = {2, 3};
        /*ArrayList<List<Integer>> ans = printArray(new ArrayList<>(), arr, 0);
        System.out.println(ans); */

        ArrayList<Integer> ans = new ArrayList<>();
        findSubsets(arr, 0, new ArrayList<>(), ans, 0);
        Collections.sort(ans);
        System.out.println(ans);
        //System.out.println(SubsetIterationDuplicates(arr));

    }

    public static ArrayList<List<Integer>> printArray(ArrayList<Integer> p, int arr[], int i) {
        if (i == arr.length) {
            ArrayList<List<Integer>> list = new ArrayList<>();
            list.add(new ArrayList<>(p));
            return list;
        }
        p.add(arr[i]);
        ArrayList<List<Integer>> left = printArray(p, arr, i + 1);
        p.remove(p.size() - 1);
        ArrayList<List<Integer>> right = printArray(p, arr, i + 1);
        left.addAll(right);
        return left;
    }

    public static List<List<Integer>> SubsetIteration(int arr[]) {
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        for (int num : arr) {
            int n = outer.size();
            for (int i = 0; i < n; i++) {
                List<Integer> internal = new ArrayList<>(outer.get(i));
                internal.add(num);
                outer.add(internal);
            }
        }
        outer.remove(0);
        return outer;
    }

    public static List<List<Integer>> SubsetIterationDuplicates(int arr[]) {
        Arrays.sort(arr);
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        int end = 0;
        for (int i = 0; i < arr.length; i++) {
            int start = 0;

            if (i > 0 && arr[i] == arr[i - 1]) {
                start = end;
            }
            end = outer.size();
            int n = outer.size();
            for (int j = start; j < n; j++) {
                List<Integer> internal = new ArrayList<>(outer.get(i));
                internal.add(arr[i]);
                outer.add(internal);
            }
        }
        outer.remove(0);
        return outer;
    }

    public static void findSubsets(int arr[], int i, ArrayList<Integer> list, ArrayList<Integer> ans, int sum) {
        if (i == arr.length) {

            ans.add(sum);
            return;
        }

        findSubsets(arr, i + 1, list, ans, sum + arr[i]);

        findSubsets(arr, i + 1, list, ans, sum);
    }
}
