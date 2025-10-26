
public class Skipletter {

    public static void main(String[] args) {
        /*  String ans = skip2("baaaaccad", 'a', 0);
        System.out.println(ans); */
        //System.out.println(skipApple("", "apple", "applesameer"));
        System.out.println(skipApple2("apple", "sameerapplesameer"));
    }

    private static String skip(String str, char c, int i, String newStr) {
        if (i == str.length()) {
            return newStr;
        }
        char ch = str.charAt(i);
        if (ch == c) {
            return skip(str, c, i + 1, newStr);
        } else {
            return skip(str, c, i + 1, newStr + ch);
        }
    }

    private static String skip2(String str, char c, int i) {
        String newStr = "";
        if (i == str.length()) {
            return newStr;
        }
        char ch = str.charAt(i);
        if (ch == c) {
            return skip2(str, c, i + 1);
        } else {
            return ch + skip2(str, c, i + 1);
        }
    }

    public static String skipApple(String p, String word, String up) {
        if (up.isEmpty()) {
            return p;
        }
        char ch = up.charAt(0);
        if (up.startsWith(word)) {
            return skipApple(p, word, up.substring(word.length()));
        } else {
            return skipApple(p + ch, word, up.substring(1));
        }
    }

    public static String skipApple2(String word, String up) {
        if (up.isEmpty()) {
            return "";
        }
        char ch = up.charAt(0);
        if (up.startsWith(word)) {
            return skipApple2(word, up.substring(word.length()));
        } else {
            return ch + skipApple2(word, up.substring(1));
        }
    }
}
