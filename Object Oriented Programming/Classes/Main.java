
public class Main {

    public static void main(String[] args) {
        Student[] students = new Student[5];
        //Student student1 = new Student();
        Student student2 = new Student(1, "sheema", 89.0f);
        student2.marks = 99.9f;
        /*  student1.rno = 1;
        student1.name = "sameer"; */
        //student1.marks = 1.3f;
        /*  students[0] = student1;
        System.out.println(students[0].marks); */
        System.out.println(student2.rno);
        System.out.println(student2.name);
        System.out.println(student2.marks);
        student2.greet();
    }
}

class Student {

    void greet() {
        System.out.println("My name is " + this.name);
    }

    public Student(int rno, String name, float marks) {
        this.rno = rno;
        this.name = name;
        this.marks = marks;
    }

    int rno;
    String name;
    float marks = 90.0f;
}
