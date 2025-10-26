
public class Knights {

    public static void main(String[] args) {
        boolean board[][] = new boolean[4][4];
        printKnights(board, 0, 0, 4);
    }

    public static void printKnights(boolean board[][], int row, int col, int knight) {
        if (knight == 0) {
            display(board);
            System.out.println();
            return;
        }
        if (row == board.length) {
            return;
        }
        if (board.length == row && board[0].length == col) {
            return;
        }
        if (col == board[0].length) {
            printKnights(board, row + 1, 0, knight);
            return; // important!
        }
        int count = 1;
        if (col < board[0].length) {
            if (isSafe(board, row, col)) {
                board[row][col] = true;
                printKnights(board, row, col + 1, knight - 1);
                board[row][col] = false;
            }
        }
        printKnights(board, row, col + 1, knight);

    }

    private static boolean isSafe(boolean[][] board, int row, int col) {
        if (isValid(board, row - 2, col + 1)) {
            if (board[row - 2][col + 1]) {
                return false;
            }
        }
        if (isValid(board, row - 2, col - 1)) {
            if (board[row - 2][col - 1]) {
                return false;
            }
        }
        if (isValid(board, row - 1, col + 2)) {
            if (board[row - 1][col + 2]) {
                return false;
            }
        }
        if (isValid(board, row - 1, col - 2)) {
            if (board[row - 1][col - 2]) {
                return false;
            }
        }
        return true;
    }

    private static void display(boolean[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j]) {
                    System.out.print("K");
                } else {
                    System.out.print("X");
                }
            }
            System.out.println();
        }
    }

    public static boolean isValid(boolean arr[][], int row, int col) {
        if (row >= 0 && row < arr.length && col >= 0 && col < arr[0].length) {
            return true;
        }
        return false;
    }
}
