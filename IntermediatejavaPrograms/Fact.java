
public class Fact {
    public static void main(String[] args) {

        int num = 5;
        int factorial = 1;
        /*
         * int i=1;
         * while (i <= num) {
         * factorial = factorial * i;
         * i++;
         * }
         * System.out.println(factorial);
         */
        for (int i = 1; i <= num; i++) {
            factorial = factorial * i;
        }
        System.out.println(factorial);
    }
}
