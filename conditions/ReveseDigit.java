
public class ReveseDigit {
    public static void main(String[] args) {
        int num = 235;

        int newNum = 0;
        while (num > 0) {
            int rem = num % 10;
            num = num / 10;
            newNum = (newNum * 10) + rem;

        }
        System.out.println(newNum);
    }
}
