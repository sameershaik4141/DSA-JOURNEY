
public class Pattern1 {
  public static void main(String[] args) {
    // pat1(4);
    // pat2(4);
    // pat3(4);
    // pat28(4);
    // pat6(5);
    // pat17(5);
    pat31(4);
  }

  static void pat1(int n) {
    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= n; j++) {
        System.out.print("* ");
      }
      System.out.println();
    }
  }

  static void pat2(int n) {
    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= i; j++) {
        System.out.print("* ");
      }
      System.out.println();
    }
  }

  static void pat3(int n) {
    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= n - i + 1; j++) {
        System.out.print("* ");
      }
      System.out.println();
    }
  }

  static void pat4(int n) {
    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= i; j++) {
        System.out.print(j + " ");
      }
      System.out.println();
    }
  }

  static void pat5(int n) {
    for (int i = 1; i <= 2 * n - 1; i++) {
      int c = i <= n ? i : 2 * n - i;
      for (int j = 1; j <= c; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  static void pat28(int n) {
    for (int i = 1; i <= 2 * n - 1; i++) {
      int c = i <= n ? i : 2 * n - i;
      int spaces = n - c;
      for (int s = 1; s <= spaces; s++) {
        System.out.print(" ");
      }

      for (int j = 1; j <= c; j++) {
        System.out.print("* ");
      }
      System.out.println();
    }
  }

  static void pat6(int n) {
    for (int i = 1; i <= n; i++) {
      int c = i <= n ? i : 2 * n - i;
      int spaces = n - c;
      for (int s = 1; s <= spaces; s++) {
        System.out.print(" ");
      }

      for (int j = 1; j <= c; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  static void pat17(int n) {
    for (int i = 1; i <= n; i++) {

      int spaces = n - i;
      for (int s = 1; s <= spaces; s++) {
        System.out.print(" ");
      }

      for (int j = i; j >= 1; j--) {
        System.out.print(j);
      }
      for (int j = 2; j <= i; j++) {
        System.out.print(j);
      }
      System.out.println();
    }
  }

  static void pat30(int n) {
    for (int i = 1; i <= 2 * n - 1; i++) {
      int c = i <= n ? i : 2 * n - i;
      int spaces = n - c;
      for (int s = 1; s <= spaces; s++) {
        System.out.print(" ");
      }

      for (int j = c; j >= 1; j--) {
        System.out.print(j);
      }
      for (int j = 2; j <= c; j++) {
        System.out.print(j);
      }
      System.out.println();
    }
  }

  static void pat31(int n) {
    n = 2 * n;
    for (int i = 0; i <= n; i++) {
      for (int j = 0; j <= n; j++) {
        int left = j;
        int right = n - left;
        int up = i;
        int down = n - up;
        int ans = Math.min(left, right);
        ans = Math.min(ans, up);
        ans = Math.min(ans, down);
        ans = 4 - ans;
        System.out.print(ans);
      }
      System.out.println();
    }
  }
}
