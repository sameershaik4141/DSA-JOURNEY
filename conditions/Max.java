
import java.util.Scanner;

public class Max {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int max = 0;
        while (x != 0) {
            if (x > max) {
                max = x;
            }
            x = sc.nextInt();
        }
        System.out.println(max);
    }
}
