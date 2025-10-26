
class Student {

    int rollno;
    int marks;

    public Student(int rollno, int marks) {
        this.rollno = rollno;
        this.marks = marks;
    }
}

public class Main {

    public static void main(String[] args) {
        Student sameer = new Student(1, 100);
        Student mallesh = new Student(2, 98);
        if (mallesh.marks < sameer.marks) {
            System.out.println("Sameer has more marks");
        }

    }
}
