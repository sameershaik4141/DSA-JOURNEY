
public class BinaryAlgorithm {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 20, 25, 27, 28 };
        int target = 5;
        BinaryAlgorithm obj = new BinaryAlgorithm();
        int ans = obj.search(arr, target);
        System.out.println(ans);
    }

    public int search(int arr[], int target) {
        int start = 0;
        int end = arr.length - 1;
        int mid = 0;
        while (start <= end) {
            mid = start + ((end - start) / 2);
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }
}
