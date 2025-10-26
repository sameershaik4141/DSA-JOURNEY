
import java.sql.Array;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws CloneNotSupportedException {
        Human h1 = new Human(1, 90);
        Human h2 = h1.clone();
        h2.age = 100;

        System.out.println("Original: " + h1.age + " " + h1.marks);
        System.out.println("Cloned: " + h2.age + " " + h2.marks);
        // System.out.println(Arrays.toString(h1.arr));
    }
}
