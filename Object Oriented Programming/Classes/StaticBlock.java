
public class StaticBlock {

    static int a = 29;

    public static void main(String[] args) {
        System.out.println("this is main mthod");
    }

    static {
        System.out.println("This is a static block");
        int b = a * 2;
        System.out.println(b);
    }
}
