
public class Subtract {
    public static void main(String[] args) {
        int n = 234;
        int sum = calcSum(n);
        int product = calcProd(n);
        int ans = product - sum;
        System.out.println(ans);
    }

    public static int calcSum(int n) {
        int rem = 0;
        int sum = 0;
        while (n > 0) {
            rem = n % 10;
            sum += rem;
            n = n / 10;
        }
        return sum;
    }

    public static int calcProd(int n) {
        int rem = 0;
        int product = 1;
        while (n > 0) {
            rem = n % 10;
            product *= rem;
            n = n / 10;
        }
        return product;
    }

}
