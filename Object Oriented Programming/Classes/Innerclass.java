
public class Innerclass {

    static class Test {

        static String name;

        Test(String name) {
            Test.name = name;
        }
    }

    public static void main(String[] args) {
        Test t1 = new Test("sameer");
        Test t2 = new Test("rahul");
        System.out.println(Test.name);
        System.out.println(t2.name);

    }
}
