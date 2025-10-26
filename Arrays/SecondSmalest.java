public class SecondSmalest {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 7, 7, 6 };
        int smallest = 100;
        int SecondSmallest = 200;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < smallest) {
                SecondSmallest = smallest;
                smallest = arr[i];
            } else if (arr[i] > smallest && arr[i] < SecondSmallest) {
                SecondSmallest = arr[i];
            }
        }
        System.out.println(SecondSmallest);
    }
}
