
public class Prime {
    public static void main(String[] args) {
        int a = 1;
        int b = 100;
        for (int i = a; i < b; i++) {
            if (getPrime(i)) {
                System.out.print(i + "\t");
            }
        }
        // getPrime(i);
    }

    static boolean getPrime(int n) {
        if (n <= 1) {
            return false;
        }
        int c = 2;
        while (c * c <= n) {
            if (n % c == 0) {
                return false;
            }
            c++;
        }
        if (c * c > n) {
            return true;
        } else {
            return false;
        }
    }
}
