
public class Program1 {

    public static void main(String[] args) {
        System.out.println("iam handling exception");
        try {
            String name = "sameer";
            if (name.equals("sameer")) {
                // Explicitly throw your custom exception
                throw new MyExceptions("hello");
            }
        } catch (MyExceptions e) {
            // This block handles your custom exception
            System.out.println(e.getMessage());
        } catch (Exception e) {
            // This block handles any other exceptions
            System.out.println(e.getMessage());
        }
    }
}
