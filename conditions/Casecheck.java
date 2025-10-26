
import java.util.Scanner;

public class Casecheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = 'a';
        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("It is in Upper Case");
        } else {
            System.out.println("It is in Lower case");
        }

    }
}
