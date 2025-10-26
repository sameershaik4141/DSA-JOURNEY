public class even {
  public static void main(String[] args) {
    int number = 42;
    if ((number & 1) == 0) {
      System.out.println("Even");
    } else {
      System.out.println("Odd");
    }
  }
}
