public class LeastCommon {
    public static void main(String[] args) {
        int a = 30;
        int b = 40;
        int hcf = findHcf(a, b);
        int lcm;
        lcm = (a * b) / hcf;
        System.out.println(lcm);
    }

    public static int findHcf(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
