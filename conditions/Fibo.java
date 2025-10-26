
import java.util.Scanner;

public class Fibo {
    public static void main(String[] args) {
        int first = 0;
        int second = 1;
        int i = 2;

        int n = 7;
        while (i <= n) {
            int temp = second;
            second = first + second;
            first = temp;
            i++;
        }
        System.out.println(second);
    }
}
