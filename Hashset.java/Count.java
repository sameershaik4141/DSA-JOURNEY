
import java.util.HashSet;
import java.util.Scanner;

class Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = { 1, 3, 2, 1, 3 };
        int hash[] = new int[13];
        for (int i = 0; i < arr.length; i++) {
            hash[arr[i]]++;
        }
        int number = 2;
        System.out.println(hash[number]);
        /*
         * int q = sc.nextInt();
         * int number;
         * while (q > 0) {
         * number = sc.nextInt();
         * System.out.println(hash[number]);
         * q--;
         * }
         */

    }
}
