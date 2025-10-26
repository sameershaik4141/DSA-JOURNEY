
import java.util.Scanner;

class Arm {
    public static void main(String[] args) {
        int a = 140;
        int b = 400;
        for (int i = a; i <= b; i++) {
            int num = i;
            int digits = findDigits(num);
            int giveNum = num;
            int temp = 0;
            while (num > 0) {
                int lastDigit = num % 10;
                temp += (Math.pow(lastDigit, digits));
                num = num / 10;
            }
            if (giveNum == temp) {
                System.out.println("it is armstrong number : " + giveNum);
            }
        }

    }

    public static int findDigits(int n) {
        int count = 0;
        while (n > 0) {
            n = n / 10;
            count++;
        }
        return count;
    }

}
