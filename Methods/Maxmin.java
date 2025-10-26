
public class Maxmin {
    public static void main(String args[]) {
        int a = 10;
        int b = 20;
        int c = 30;
        Maxmin obj = new Maxmin();
        int max = obj.findMax(a, b, c);
        System.out.println(max);
        int min = obj.findMin(a, b, c);
        System.out.println(min);
    }

    int findMax(int a, int b, int c) {
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }
        return max;
    }

    int findMin(int a, int b, int c) {
        int max = a;
        if (b < max) {
            max = b;
        }
        if (c < max) {
            max = c;
        }
        return max;
    }
}
