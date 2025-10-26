
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class Permutation {

    public static void main(String[] args) {
        /*  String str = "abc";
        printPermutation("", str); */
        System.out.println(printPermutation2("", "abc"));
    }

    public static void printPermutation(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }
        int n = p.length();
        char ch = up.charAt(0);
        for (int i = 0; i <= n; i++) {
            String first = p.substring(0, i);
            String second = ch + p.substring(i, p.length());
            printPermutation(first + second, up.substring(1));
        }
    }

    public static ArrayList<String> printPermutation2(String p, String up) {
        ArrayList<String> list = new ArrayList<>();
        if (up.isEmpty()) {

            list.add(p);
            return list;
        }
        int n = p.length();
        char ch = up.charAt(0);
        ArrayList<String> ans = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            String first = p.substring(0, i);
            String second = ch + p.substring(i, p.length());
            ans = printPermutation2(first + second, up.substring(1));
            list.addAll(ans);
        }
        return list;
    }
}
