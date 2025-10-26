public class findPower {
  public static void main(String[] args) {
    int base = 3;
    int ans = 1;
    int n = 7;
    while (n > 0) {
      int number = n & 1;
      if (number == 1) {
        ans = ans * base;
      }

      base *= base;
      n = n >> 1;
    }
    System.out.println(ans);
  }
}
