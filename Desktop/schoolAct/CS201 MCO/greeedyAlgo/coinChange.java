package greeedyAlgo;
import java.util.*;

public class coinChange {

    public void getCoinChange(int n, int amount, int coins[]) {
        
        Arrays.sort(coins);

        int remaining = amount;
        int totalCoins = 0;

        System.out.println("\nCoins selected:");
        for (int i = n - 1; i >= 0; i--) {
            int count = remaining / coins[i];
            if (count > 0) {
                System.out.println(coins[i] + " x " + count);
                totalCoins += count;
                remaining %= coins[i];
            }
        }
        System.out.println("Total coins: " + totalCoins);
        System.out.println("Remaining amount: " + remaining);
        if (remaining == 0) {
            System.out.println("Exact amount achieved!");
        } else {
            System.out.println("Exact amount cannot be made using these coins.");
        }
    }
}