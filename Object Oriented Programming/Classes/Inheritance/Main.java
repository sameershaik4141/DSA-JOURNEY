
class Box {

    double l;
    double w;
    double h;

    Box() {
        this.l = -1;
        this.h = -1;
        this.w = -1;
    }

    Box(double side) {
        this.l = side;
        this.h = side;
        this.w = side;
    }

    Box(double l, double h, double w) {
        this.l = l;
        this.h = h;
        this.w = w;
    }

    public void display() {
        System.out.println("Running the box");
    }
}

public class Main {

    public static void main(String[] args) {
        /*  Box b1 = new Box(1.2, 3.2, 4.5);
        System.out.println(b1.l + " " + b1.h + " " + b1.w); */
 /* Boxweight bw = new Boxweight();
        System.out.println(bw.l + " " + bw.weight); */
        //Box b5=new Boxweight(1.2,2.2,3.2,5.4);
       

    }
}
