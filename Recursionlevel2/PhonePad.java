
import java.util.ArrayList;

public class PhonePad {

    public static void main(String[] args) {
        String pressed = "21";
        System.out.println(pad("", pressed));
    }

    public static ArrayList<String> pad(String p, String up) {
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        int digit = up.charAt(0) - '0';
        int start = (digit - 1) * 3;
        int end = digit * 3;
        ArrayList<String> ans = new ArrayList<>();
        for (int i = start; i < end; i++) {
            char ch = (char) (i + 'a');
            ans.addAll(pad(p + ch, up.substring(1)));
        }
        return ans;
    }

    public static void pad2(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }
        int digit = up.charAt(0) - '0';
        int start = (digit - 1) * 3;
        int end = digit * 3;

        for (int i = start; i < end; i++) {
            char ch = (char) (i + 'a');
            pad(p + ch, up.substring(1));
        }

    }

}
