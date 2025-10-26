
public class myFibo {

    public static void main(String[] args) {
        System.out.println(fib(4));
    }

    public static int fib(int n) {

        return (int) (Math.pow(((1 + Math.sqrt(5)) / 2), n) / Math.sqrt(5));
    }
}
