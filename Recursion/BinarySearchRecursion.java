
public class BinarySearchRecursion {
  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8 };
    int ans = recur(arr, 5, 0, arr.length - 1);
    System.out.println(ans);
  }

  public static int recur(int arr[], int target, int start, int end) {
    if (start > end) {
      return -1;
    } 
    int mid = start + (end - start) / 2;

    if (arr[mid] == target) {
      return mid;
    } else if (arr[mid] < target) {
      return recur(arr, target, mid + 1, end);
    } else {
      return recur(arr, target, start, mid - 1);
    }
  }
}
