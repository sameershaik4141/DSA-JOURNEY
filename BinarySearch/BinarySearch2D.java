
import java.lang.reflect.Array;
import java.util.Arrays;

public class BinarySearch2D {
  public static void main(String[] args) {
    int arr[][] = {
        { 1, 2, 3, 4 },
        { 5, 6, 7, 8 },
        { 9, 10, 11, 12 },
        { 13, 14, 15, 16 }
    };
    int target = 16;
    System.out.println(Arrays.toString(search(arr, target)));
  }

  public static int[] search(int arr[][], int target) {
    int row = arr.length;
    int cols = arr[0].length;
    if (row == 1) {
      return binarySearch(arr, 0, 0, cols - 1, target);
    }
    int rstart = 0;
    int rend = arr.length - 1;
    int cmid = cols / 2;
    while (rstart < rend - 1) {
      int mid = rstart + (rend - rstart) / 2;
      if (arr[mid][cmid] == target) {
        return new int[] { mid, cmid };
      } else if (arr[mid][cmid] < target) {
        rstart = mid;
      } else {
        rend = mid;
      }
    }
    if (arr[rstart][cmid] == target) {
      return new int[] { rstart, cmid };
    }
    if (arr[rstart + 1][cmid] == target) {
      return new int[] { rstart + 1, cmid };
    }
    if (target <= arr[rstart][cmid - 1]) {
      return binarySearch(arr, rstart, 0, cmid - 1, target);
    }
    if (arr[rstart][cmid + 1] < target && target <= arr[rstart][cols - 1]) {
      return binarySearch(arr, rstart, cmid + 1, cols - 1, target);
    }
    if (target <= arr[rstart + 1][cmid - 1]) {
      return binarySearch(arr, rstart + 1, 0, cmid - 1, target);
    } else {
      return binarySearch(arr, rstart + 1, cmid + 1, cols - 1, target);
    }
  }

  public static int[] binarySearch(int arr[][], int row, int cStart, int cEnd, int target) {
    while (cStart <= cEnd) {
      int mid = cStart + (cEnd - cStart) / 2;
      if (arr[row][mid] == target) {
        return new int[] { row, mid };
      }
      if (arr[row][mid] < target) {
        cStart = mid + 1;
      } else {
        cEnd = mid - 1;
      }
    }
    return new int[] { -1, -1 };
  }
}
