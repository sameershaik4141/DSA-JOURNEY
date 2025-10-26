
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class Subset {

    public static void main(String[] args) {
        String up = "abc";
        //findSubset("", up);
        System.out.println(findSubsetArr("", up));
    }

    private static void findSubset(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        findSubset(p + ch, up.substring(1));
        findSubset(p, up.substring(1));
    }

    private static void findSubset2(String p, int i, String up) {
        if (i == up.length()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(i);
        findSubset2(p + ch, i + 1, up);
        findSubset2(p, i + 1, up);
    }

    private static ArrayList<String> findSubsetArr(String p, String up) {
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);
        ArrayList<String> left = findSubsetArr(p + ch, up.substring(1));
        ArrayList<String> right = findSubsetArr(p, up.substring(1));
        left.addAll(right);
        return left;
    }
}
