
public class BinarySearchSqrt {

    public static void main(String[] args) {
        int n = 40;
        int r = bs(n);
        double root = r;
        double incr = 0.1;
        for (int i = 0; i < 3; i++) {
            while (root * root <= n) {
                root += incr;
            }
            root -= incr;
            incr = incr / 10;
        }
        System.out.println(root);
    }

    public static int bs(int target) {
        int start = 0;

        int end = 36;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (mid * mid > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return end;
    }
}
