public class betterForLongsub {
    public static void main(String[] args) {
        int arr[] = { 1, 1, 1, 2, 2, 3, 3, 4, 99, 99, 100, 100 };
        int lastSmaller = Integer.MIN_VALUE;

        int count = 0;
        int longest = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] - 1 == lastSmaller) {

                count = count + 1;
                lastSmaller = arr[i];
                longest = Math.max(count, longest);
            } else if (arr[i]-1!= lastSmaller) {
                count = 1;
                lastSmaller = arr[i];
            }

        }
        System.out.println(longest);
    }
}
