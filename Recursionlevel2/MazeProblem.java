
import java.lang.reflect.Array;
import java.util.ArrayList;

public class MazeProblem {

    public static void main(String[] args) {
        boolean arr[][] = {{true, true, true},
        {true, false, true
        },
        {true, true, true}
        };
        //System.out.println(findPath("", 2, 2, arr));
        //findPath2("", 2, 2, arr);
        //System.out.println(findPathRet("", 2, 2, arr));
        /*  System.out.println(findPathDiagnol("", 2, 2, arr)); */
        System.out.println(findPathObstacle("", 0, 0, arr));

    }

    public static int findPath(String p, int i, int j, boolean arr[][]) {
        if (i == 0 || j == 0) {

            return 1;
        }

        int left = findPath(p + "R", i - 1, j, arr);

        int right = findPath(p + "D", i, j - 1, arr);
        return left + right;
    }

    public static void findPath2(String p, int i, int j, boolean arr[][]) {
        if (i == 0 && j == 0) {
            System.out.println(p);
            return;
        }
        if (i > 0) {
            findPath2(p + "R", i - 1, j, arr);
        }
        if (j > 0) {
            findPath2(p + "D", i, j - 1, arr);
        }
    }

    public static ArrayList<String> findPathRet(String p, int i, int j, boolean arr[][]) {
        if (i == 0 && j == 0) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        if (i > 0) {
            ans.addAll(findPathRet(p + "R", i - 1, j, arr));
        }
        if (j > 0) {
            ans.addAll(findPathRet(p + "D", i, j - 1, arr));
        }

        return ans;
    }

    public static ArrayList<String> findPathDiagnol(String p, int i, int j, boolean arr[][]) {
        if (i == 0 && j == 0) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        if (i > 0 && j > 0) {
            ans.addAll(findPathDiagnol(p + "D", i - 1, j - 1, arr));
        }
        if (i > 0) {
            ans.addAll(findPathDiagnol(p + "H", i - 1, j, arr));
        }
        if (j > 0) {
            ans.addAll(findPathDiagnol(p + "V", i, j - 1, arr));
        }
        return ans;
    }

    public static ArrayList<String> findPathObstacle(String p, int i, int j, boolean arr[][]) {
        if (i == arr[0].length - 1 && j == arr.length - 1) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        if (arr[i][j] == false) {
            return new ArrayList<>();
        }
        ArrayList<String> ans = new ArrayList<>();
        if (i < arr[0].length - 1) {
            ans.addAll(findPathObstacle(p + "R", i + 1, j, arr));
        }
        if (j < arr.length - 1) {
            ans.addAll(findPathObstacle(p + "D", i, j + 1, arr));
        }

        return ans;
    }

}
