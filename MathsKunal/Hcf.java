
public class Hcf {

    public static void main(String[] args) {
        int a = 18;
        int b = 27;
        //logic hcf(18,27) is hcf(rem(b,a),a);
        //when remainder of a become zero answer at the b;
        /*  while (a != 0) {
            int temp = a;
            a = b % a;
            b = temp;
        }
        System.out.println(b); */
        int hcf = findHcf(a, b);
        System.out.println(hcf);
    }

    public static int findHcf(int a, int b) {
        if (a == 0) {
            return b;
        }
        return findHcf(b % a, a);
    }
}
