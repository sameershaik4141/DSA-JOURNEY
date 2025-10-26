
class Modifiers {

    private String name;
    private int number;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
}

public class Main {

    public static void main(String[] args) {
        Modifiers obj = new Modifiers();
        obj.setName("Sameer");
        System.out.print(obj.getName());
        Modifiers obj2 = new Modifiers();
        System.out.print(obj2.getName());
    }
}
