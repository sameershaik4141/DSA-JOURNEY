
import java.util.HashMap;

public class Mapss {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 1, 1, 1, 14, 6, 3 };
        int n = arr.length;
        int len = 0;
        int withSum = 3;

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];
                if (sum == withSum) {
                    len = Math.max(len, j - i + 1);
                }
            }
        }
        System.out.println(len);
    }
}
