
class Singleton {
// Singleton only one object is created

    private static Singleton myname;

    private Singleton(String name) {

    }
    public static Singleton getInstance(String name) {
        if (myname == null) {
            myname = new Singleton(name);
        }
        return myname;
    }

}

public class ForCallSingleton {

    public static void main(String[] args) {
        Singleton obj1 = Singleton.getInstance("name");
        Singleton obj2 = Singleton.getInstance("sameer");
        System.out.println(obj1);
        System.out.println(obj2);
    }
}
