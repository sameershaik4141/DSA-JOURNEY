
abstract class Parent {

    static int age;

    public Parent(int age) {
        this.age = age;
    }

    abstract void career(String name);

    abstract void patner(String name, int age);
}

class Son extends Parent {

    public Son(int age) {
        super(age);

    }

    @Override
    void career(String name) {
        System.out.println("This is doctor");
    }

    @Override
    void patner(String name, int age) {
        System.out.println("i wanna marry her.Her age is 21");

    }
}

class Daughter extends Parent {

    public Daughter(int age) {
        super(age);
        //TODO Auto-generated constructor stub
    }

    @Override
    void career(String name) {

        System.out.println("I want to become a code");
    }

    @Override
    void patner(String name, int age) {
        System.out.println("i wanna marry iron man his age 50");
    }

}

public class Main {

    public static void main(String[] args) {
        Son s1 = new Son(0);
        s1.career("name");
        Daughter d1 = new Daughter(25);
        d1.career("");
        System.out.println(Parent.age);
    }
}
