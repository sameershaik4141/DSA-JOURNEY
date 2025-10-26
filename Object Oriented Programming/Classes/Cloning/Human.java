
public class Human implements Cloneable {

    int age;
    int marks;
    int arr[];

    public Human(int age, int marks) {
        this.age = age;
        this.marks = marks;
        this.arr = new int[]{1, 2, 3, 4};
    }

    public Human(Human other) {
        this.age = other.age;
        this.marks = other.marks;
    }

    @Override
    public Human clone() throws CloneNotSupportedException {
        return (Human) super.clone();
    }
}
