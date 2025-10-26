
public class SeivePrimes {

    public static void main(String args[]) {
        int n = 20;
        boolean arr[] = new boolean[n + 1];
        findPrime(n, arr);
    }

    public static void findPrime(int n, boolean arr[]) {
        for (int i = 2; i * i <= n; i++) {
            if (!arr[i]) {
                for (int j = 2 * i; j < n; j += i) {
                    arr[j] = true;
                }
            }
        }
        for (int i = 2; i < n; i++) {
            if (!arr[i]) {
                System.out.print(i + " ");
            }
        }
    }
}
