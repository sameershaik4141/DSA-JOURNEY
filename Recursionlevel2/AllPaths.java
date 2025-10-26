
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AllPaths {

    public static void main(String[] args) {
        boolean arr[][] = {
            {true, true, true},
            {true, true, true},
            {true, true, true}
        };
        //System.out.println(findPathObstacle("", 0, 0, arr));
        //System.out.println(findMazellpaths("", arr, 0, 0));
        int path[][] = new int[3][3];
        allPathsprint("", arr, 0, 0, path, 0);
    }

    public static ArrayList<String> findPathObstacle(String p, int i, int j, boolean arr[][]) {
        if (i == arr[0].length - 1 && j == arr.length - 1) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        if (i < arr[0].length - 1 && arr[i][j] == true) {
            arr[i][j] = false;
            ans.addAll(findPathObstacle(p + "D", i + 1, j, arr));
            arr[i][j] = true;
        }
        if (j < arr.length - 1 && arr[i][j] == true) {
            arr[i][j] = false;
            ans.addAll(findPathObstacle(p + "R", i, j + 1, arr));
            arr[i][j] = true;
        }
        if (i > 0 && arr[i][j] == true) {
            arr[i][j] = false;
            ans.addAll(findPathObstacle(p + "U", i - 1, j, arr));
            arr[i][j] = true;
        }
        if (j > 0 && arr[i][j] == true) {
            arr[i][j] = false;
            ans.addAll(findPathObstacle(p + "L", i, j - 1, arr));
            arr[i][j] = true;
        }

        return ans;
    }

    public static ArrayList<String> findMazellpaths(String p, boolean arr[][], int i, int j) {
        if (i == arr.length - 1 && j == arr[0].length - 1) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        if (!arr[i][j]) {
            return new ArrayList<>();
        }
        arr[i][j] = false;
        if (i < arr.length - 1) {
            ans.addAll(findMazellpaths(p + "D", arr, i + 1, j));
        }
        if (j < arr[0].length - 1) {
            ans.addAll(findMazellpaths(p + "R", arr, i, j + 1));
        }
        if (i > 0) {
            ans.addAll(findMazellpaths(p + "U", arr, i - 1, j));
        }
        if (j > 0) {
            ans.addAll(findMazellpaths(p + "L", arr, i, j - 1));
        }
        arr[i][j] = true;
        return ans;
    }

    public static void allPathsprint(String p, boolean arr[][], int i, int j, int path[][], int step) {
        if (i == arr.length - 1 && j == arr[0].length - 1) {
            path[i][j] = step;
            for (int a[] : path) {
                System.out.println(Arrays.toString(a));
            }
            System.out.println(p);
            return;
        }

        ArrayList<String> ans = new ArrayList<>();
        if (!arr[i][j]) {
            return;
        }
        path[i][j] = step;
        arr[i][j] = false;
        if (i < arr.length - 1) {
            allPathsprint(p + "D", arr, i + 1, j, path, step + 1);
        }
        if (j < arr[0].length - 1) {
            allPathsprint(p + "R", arr, i, j + 1, path, step + 1);
        }
        if (i > 0) {
            allPathsprint(p + "U", arr, i - 1, j, path, step + 1);
        }
        if (j > 0) {
            allPathsprint(p + "L", arr, i, j - 1, path, step + 1);
        }
        arr[i][j] = true;

    }

}
