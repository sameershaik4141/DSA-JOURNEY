
public class SumOfDigits {

    public static void main(String[] args) {
        int n = 1342;
        System.out.println(digitSum(n));
    }

    public static int digitSum(int n) {
        if (n <= 0) {
            return 0;
        }
        return n % 10 + digitSum(n / 10);
    }

    public static int product(int n) {
        if (n <= 0) {
            return 1;
        }
        return n % 10 + product(n / 10);
    }
}
