public class SetBits {
  public static void main(String[] args) {
    int n = 25;
    System.out.println(Integer.toBinaryString(n));
    int ans = findNumberOfOnes(n);
    System.out.println(ans);
  }

  public static int findNumberOfOnes(int n) {
    int count = 0;
    while (n > 0) {
      n = n & n - 1;
      count++;
    }
    return count;
  }
}
