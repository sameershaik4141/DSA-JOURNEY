
import java.lang.annotation.Target;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

class Binary2D {
  public static void main(String args[]) {
    int arr[][] = {
        { 10, 20, 30, 40 },
        { 15, 25, 35, 45 },
        { 28, 29, 37, 49 },
        { 33, 34, 38, 50 }
    };
    int target = 29;
    ArrayList<Integer> ans = Bs(arr, target);
    for (int num : ans) {
      System.out.print(num + " ");
    }

  }

  public static ArrayList<Integer> Bs(int arr[][], int target) {
    ArrayList<Integer> ans = new ArrayList<>();
    int start = 0;
    int end = arr[0].length - 1;
    while (start < arr.length && end >= 0) {
      if (arr[start][start] == target) {
        ans.addLast(start);
        ans.addLast(start);
        return ans;
      } else if (arr[start][end] == target) {
        ans.addLast(start);
        ans.addLast(end);
        return ans;
      } else if (arr[start][end] > target) {
        end--;
      }
      start++;
    }
    return ans;
  }
}