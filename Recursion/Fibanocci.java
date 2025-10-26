public class Fibanocci {
  public static void main(String[] args) {
    for (int i = 0; i < 50; i++) {
      int ans = fiboformula(i);
      System.out.println(ans);
    }

  }

  public static int fibo(int n) {
    if (n < 2) {
      return n;
    }
    return fibo(n - 1) + fibo(n - 2);
  }

  public static int fiboformula(int n) {
    int ans = (int) ((Math.pow(((1 + Math.sqrt(5)) / 2), n))
        / (Math.sqrt(5)));
    return ans;
  }
}
