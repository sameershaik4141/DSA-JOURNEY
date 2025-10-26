
interface Engine {

    int VALUE1 = 10;

    void start();

    void stop();

    void acc();
}

interface brake {

    void brake();

    void start();
}

interface Media {

    void start();

    void stop();
}

class Car implements Engine, brake, Media {

    @Override
    public void start() {
        System.out.println("Starting the engine like normal car");
    }

    @Override
    public void stop() {
        System.out.println("stoping the engine like normal car");

    }

    @Override
    public void acc() {
        System.out.println("The car is acclerating");
    }

    @Override
    public void brake() {
        System.out.println("The brake is applied");
    }

}

public class Main {

    public static void main(String[] args) {

        /* m1.start();
        System.out.println(Engine.VALUE1);  */
 /*  Car c1 = new Car();
        c1.start();
        c1.acc();
        c1.brake(); */
 /*  brake e1 = new Car();
        e1.brake();
         */
        Media m1 = new Car();
        m1.start();
    }
}
