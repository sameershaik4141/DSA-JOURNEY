
import java.util.Scanner;

public class characHashing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "abcabcbaaaaaaaa";
        int hash[] = new int[256];
        for (int i = 0; i < s.length(); i++) { 
            hash[s.charAt(i)]++;
        }
        char ch = 'a';
        int number = hash[ch];
        System.out.println(number);
        /*
         * int q=3;
         * while(q>0){
         * char c
         * }
         */
    }
}
