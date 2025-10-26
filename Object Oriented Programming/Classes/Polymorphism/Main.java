
import java.awt.Shape;

class Shapes {

    void area() {
        System.out.println("This is the area of the shape");
    }
}

class Circle extends Shapes {

    void area() {
        System.out.println("this is the circle area");
    }
}

class Square extends Shapes {

    void area() {
        System.out.println("this is the square area");
    }
}

class Triangle extends Shapes {

    void area() {
        System.out.println("this is the Triangle area");
    }
}

public class Main {

    public static void main(String[] args) {
        Shapes obj = new Square();
        obj.area();
    }
}
