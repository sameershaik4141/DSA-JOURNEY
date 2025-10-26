import java.util.Arrays;

public class Lcm {
    public static void main(String[] args) {
        int n1[] = { 1, 2, 3 };
        int n2[] = n1;
        n2[0] = 20;
        System.out.println(Arrays.toString(n1));
        /*
         * while (n1 != n2) {
         * if (n1 > n2) {
         * n1 = n1 - n2;
         * } else {
         * n2 = n2 - n1;
         * }
         * }
         * System.out.println(n2);
         */
    }
}
