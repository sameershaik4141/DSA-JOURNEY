
public class Nqueens {

    public static void main(String[] args) {
        boolean arr[][] = new boolean[4][4];
        System.out.println(printNqueens(arr, 0));
    }
    public static int printNqueens(boolean arr[][], int row) {
        if (row == arr.length) {
            display(arr);
            System.out.println("");
            return 1;
        }
        int count=0;
        for (int col = 0; col < arr[0].length; col++) {
            if (isSafe(arr, row, col)) {
                arr[row][col] = true;
                 count=count+printNqueens(arr, row + 1);
                 arr[row][col] = false;
            }
            
        }
        return count;
    }

    private static void display(boolean[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j]) {
                    System.out.print("Q1");
                } else {
                    System.out.print("X");
                }
            }
            System.out.println();
        }
    }
    public static boolean isSafe(boolean arr[][], int row, int col) {
        for (int i = 0; i < row; i++) {
            if (arr[i][col]) {
                return false;
            }
        }

        int maxLeft = Math.min(row, col);
        for (int i = 1; i <= maxLeft; i++) {
            if (arr[row - i][col - i]) {
                return false;
            }
        }
        int maxRight = Math.min(row, arr[0].length - col - 1);
        for (int i = 1; i <= maxRight; i++) {
            if (arr[row - i][col + i]) {
                return false;
            }
        }
        return true;
    }
}
