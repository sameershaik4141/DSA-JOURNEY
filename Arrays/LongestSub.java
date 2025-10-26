public class LongestSub {

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 1, 1, 1, 1, 3, 3 };
        int k = 6;
        int ans = findSubArray(arr, k);
        System.out.println(ans);
    }

    public static int findSubArray(int arr[], int k) {
        int i = 0;
        int j = 0;
        int n = arr.length;
        int sum = 0;
        int len = 0;
        while (j < n) {
            sum += arr[j];
            while (j < n && sum > 6) {
                sum -= arr[i];
                i++;
            }
            if (sum == k) {
                len = Math.max(len, j - i + 1);
            }
            j++;
        }
        return len;
    }
}