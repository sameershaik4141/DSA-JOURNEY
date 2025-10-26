
public class Hcf {

    public static void main(String[] args) {
        int a = 18;
        int b = 27;
        while (a != 0) {
            int temp = a;
            a = b % a;
            b = temp;
        }
        System.out.println(b);
    }
}
