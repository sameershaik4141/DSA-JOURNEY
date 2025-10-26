
import java.lang.reflect.Array;
import java.util.ArrayList;

public class DiceSum {

    public static void main(String[] args) {
        /* int n = 4;
        findCombination("", n); */
 /*  int count = findCombinationcount("", 12);
        System.out.println(count); */
        System.out.println(findCombinationArr("", 4));
    }

    public static void findCombination(String p, int target) {
        if (target == 0) {
            System.out.println(p);
            return;
        }
        for (int i = 1; i <= 6 && i <= target; i++) {
            findCombination(p + i, target - i);
        }
    }

    public static int findCombinationcount(String p, int target) {
        if (target == 0) {

            return 1;
        }
        int count = 0;
        for (int i = 1; i <= 6 && i <= target; i++) {
            count = count + findCombinationcount(p + i, target - i);
        }
        return count;
    }

    public static ArrayList<String> findCombinationArr(String p, int target) {
        if (target == 0) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        for (int i = 1; i <= 6 && i <= target; i++) {
            ans.addAll(findCombinationArr(p + i, target - i));
        }
        return ans;
    }

}
