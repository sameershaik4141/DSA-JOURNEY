
public class pascal {

    public static void main(String[] args) {

        int arr[][] = {
            {1},
            {1, 1},
            {1, 2, 1},
            {1, 3, 3, 1},
            {1, 4, 6, 4, 1}
        };
        int row = 9;
        int col = 5;
        row = row - 1;
        int res = 1;
        int j = 0;
        int ans = 0;
        for (int i = 0; i < col - 1; i++) {
            res = res * (row - i);
            j = (i + 1);
            ans = res / j;
        }
        System.out.println(ans);
        printRow(5);
    }

    public static void printRow(int row) {
        int ans = 1;
        int sum = 0;
        sum += ans;
        System.out.print(ans + " ");
        for (int i = 1; i < row; i++) {
            ans = ans * (row - i);
            ans = ans / i;
            sum += ans;
            System.out.print(ans + " ");
        }

    }
}
