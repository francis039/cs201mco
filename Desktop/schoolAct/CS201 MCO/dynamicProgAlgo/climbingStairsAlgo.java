package dynamicProgAlgo;
import java.util.*;

public class climbingStairsAlgo {

    public void getClimbingStairs(int n) {
        
        if (n < 0 || n > 20) {
            System.out.println("Invalid enter a number from 0 to 20.");
        }else{
            int[] count = {0};
            List<Integer> path = new ArrayList<>();
            System.out.println("\nPossible ways:");
            printWays(n, path, count);

            System.out.println("\nTotal number of ways: " + count[0]);
        }
    }
    public static void printWays(int remaining, List<Integer> path, int[] count) {

        if (remaining == 0) {
            count[0]++;
            System.out.println(count[0] + ". " + path);
            return;
        }
        if (remaining < 0) {
            return;
        }

        path.add(1);
        printWays(remaining - 1, path, count);
        path.remove(path.size() - 1);

        path.add(2);
        printWays(remaining - 2, path, count);
        path.remove(path.size() - 1);
    }

}