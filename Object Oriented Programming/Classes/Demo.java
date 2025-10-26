
public class Demo {

    public static void main(String[] args) {
        Human sameer = new Human(21, "sameer", false);
        Human sheema = new Human(21, "sameer", false);
        System.out.println(sheema.population);
    }
}

class Human {

    int age;
    String name;
    boolean married;
    static int population = 10000;

    Human(int age, String name, boolean married) {
        this.age = age;
        this.name = name;
        this.married = married;
        Human.population += 1;
    }
}
