
public class NewtonSqrt {

    public static void main(String[] args) {
        double ans = findsqrt(36);
        System.out.printf("%.3f",ans);

    
    
    }

    public static double findsqrt(int n) {
        double x = n;
        double root = 0;
        while (true) {
            root = (0.5 * (x + (n / x)));
            if (Math.abs(root - x) < 0.5) {
                break;
            }
            x = root;
        }
        return root;
    }
}
