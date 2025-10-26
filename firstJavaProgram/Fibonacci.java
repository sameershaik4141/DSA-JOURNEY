public class Fibonacci {
    public static void main(String[] args) {
        int first = 0;
        int second = 1;
        System.out.println(first);
        System.out.println(second);
        int n = 10;
        for (int i = 2; i < 10; i++) {
            int next = first + second;
            first = second;
            second = next;
            System.out.println(next);
        }
    }
}
