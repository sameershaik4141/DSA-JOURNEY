public class Palindrome {
    public static void main(String[] args) {
        String str = "123321";
        int i = 0;
        int j = str.length() - 1;
        boolean isPalindrome = true;
        while (i <= j) {
            if (str.charAt(i) != str.charAt(j)) {
                isPalindrome = false;
                break;
            }
            i++;
            j--;
        }
        if (isPalindrome) {
            System.out.println("it is a palindrome");
        } else {
            System.out.println("it is not a palindrome");
        }
    }
}
