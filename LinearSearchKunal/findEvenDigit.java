
public class findEvenDigit {
    public static void main(String[] args) {
        int arr[] = { 2, 14, 3245, 52, 7 };
        int count = 0;
        for (int num : arr) {
            if (isEven(num)) {
                count++;
            }
        }
        /* System.out.println((int) (Math.log10(202) + 1)); */
        System.out.println(count);
    }

    private static boolean isEven(int num) {
        int digits = (int) ((Math.log10(num)) + 1);
        if (digits % 2 == 0) {
            return true;
        }
        return false;
    }
}
