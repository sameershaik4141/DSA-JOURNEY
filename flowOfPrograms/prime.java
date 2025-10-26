
import java.util.*;

public class prime {
    public static void main(String[] args) {
        boolean isPrime = true;
        int n = 10;
        int i = 2;
        while (i * i <= n) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
            i = i + 1;
        }
        if (isPrime) {
            System.out.println("it is prime number");
        } else {
            System.out.println("it is composite number");
        }
    }
}
