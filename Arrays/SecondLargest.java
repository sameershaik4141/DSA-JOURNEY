class SecondLargest {
    public static void main(String args[]) {
        int arr[] = { 1, 2, 3, 4, 5, 7, 7, 6 };
        int largest = arr[0];
        int secondLargest = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            }
            if (arr[i] < largest && arr[i] > secondLargest) {
                secondLargest = arr[i];
            }
        }
        System.out.println(secondLargest);
    }
}