import java.util.ArrayList;
import java.util.Scanner;

import dynamicProgAlgo.climbingStairsAlgo;
import dynamicProgAlgo.fibonacciAlgo;
import graphsAlgo.adjacencyListAlgo;
import graphsAlgo.adjacencyMatrixAlgo;
import greeedyAlgo.coinChange;

// This is the main program that allows users to select different algorithms and run them. //

public class mainProg {

    public static Scanner sc = new Scanner(System.in);

    public static void dynamicApplication() {

        fibonacciAlgo fib = new fibonacciAlgo();
        climbingStairsAlgo climbingstairsalgo = new climbingStairsAlgo();

        int choice, n;
        
        do {
            System.out.println("==========================================");
            System.out.println("           Algorithms Application         ");                           
            System.out.println(" 1. Fibonacci                             ");
            System.out.println(" 2. Climbing Stairs                       ");
            System.out.println(" 3. Exit                                  ");
            System.out.println("==========================================");    
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Fibonacci selected.");
                    System.out.print("Enter Fibonacci position: ");
                    n = sc.nextInt();
                    fib.getFibonacci(n);
                    break;
                case 2:
                    System.out.println("Climbing Stairs selected.");
                    System.out.print("Enter number of stairs: ");
                    n = sc.nextInt();
                    climbingstairsalgo.getClimbingStairs(n);
                    break;
                case 3:
                    System.out.println("Exiting Dynamic Programming Application.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);
    }
    public static void greeedyApplication() {

        coinChange coinschange = new coinChange();

        int choice, n;
        
        do {
            System.out.println("==========================================");
            System.out.println("           Algorithms Application         ");                           
            System.out.println(" 1. Coin Change                           ");
            System.out.println(" 2. Exit                                  ");
            System.out.println("==========================================");    
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Coin Change selected.");
                    System.out.print("Enter the number of coin types: ");
                    n = sc.nextInt();
                    if(n <= 0) {
                        System.out.println("Invalid number of coins.");
                    }else{
                        int[] coins = new int[n];
                        System.out.println("Enter those type of coins:");
                        for (int i = 0; i < n; i++) {
                            coins[i] = sc.nextInt();
                            if (coins[i] <= 0) {
                                System.out.println("Coins must be positive.");
                            }
                        }
                        System.out.print("Enter target amount: ");
                        int amount = sc.nextInt();

                        if (amount < 0) {
                            System.out.println("Amount cannot be negative.");
                        }
                        coinschange.getCoinChange(n, amount, coins);
                    }
                    break;
                case 2:
                    System.out.println("Exiting Greeedy Application.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 2);
    }
    public static void graphsApplication() {

        adjacencyMatrixAlgo adjacencymatrixalgo = new adjacencyMatrixAlgo();
        adjacencyListAlgo adjacencylistalgo = new adjacencyListAlgo();

        int choice, n;
        
        do {
            System.out.println("==========================================");
            System.out.println("           Algorithms Application         ");                           
            System.out.println(" 1. Adjacency Matrix (Directed)           ");
            System.out.println(" 2. Adjacency List   (Directed)           ");
            System.out.println(" 3. Exit                                  ");
            System.out.println("==========================================");    
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Adjacency Matrix selected.");

                    System.out.print("Enter number of vertices: ");
                    n = sc.nextInt();
                    if(n <= 0) {
                        System.out.println("Invalid number of vertices.");
                    }else{
                        int[][] matrix = new int[n][n];

                        System.out.print("Enter number of edges: ");
                        int m = sc.nextInt();

                        if(m <= 0){
                            System.out.println("Invalid number of edges.");
                        }else{
                            for (int i = 0; i < m; i++) {
                                System.out.print("Enter edge (from to): ");
                                int from = sc.nextInt();
                                int to = sc.nextInt();
                                matrix[from][to] = 1;
                            }
                            adjacencymatrixalgo.getAdjacencyMatrix(n, matrix);
                        }
                    }
                    break;
                case 2:
                    System.out.println("Adjacency List selected.");
                    System.out.print("Enter number of vertices: ");
                    n = sc.nextInt();

                    if(n <= 0) {
                        System.out.println("Invalid number of vertices.");
                    }else{
                        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
                        for (int i = 0; i < n; i++) {
                            graph.add(new ArrayList<>());
                        }

                        System.out.print("Enter number of edges: ");
                        int m = sc.nextInt();
        
                        if(m <= 0){
                            System.out.println("Invalid number of edges.");
                        }else{
                            for (int i = 0; i < m; i++) {
                                System.out.print("Enter edge (from to): ");
                                int from = sc.nextInt();
                                int to = sc.nextInt();
                                graph.get(from).add(to);
                            }
                            adjacencylistalgo.getAdjacencyList(n, graph);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Exiting Graphs Application.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);
    }
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n=========================================");
            System.out.println("=             Algo Application          =");
            System.out.println("=========================================");
            System.out.println("= TOPICS:                               =");
            System.out.println("= 1. Dynamic Programming                =");
            System.out.println("= 2. Greeedy                            =");
            System.out.println("= 3. Graphs                             =");
            System.out.println("= 4. Exit                               =");
            System.out.println("=========================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Dynamic Programming selected.");
                    dynamicApplication();
                    break;
                case 2:
                    System.out.println("Greeedy selected.");
                    greeedyApplication();
                    break;
                case 3:
                    System.out.println("Graphs selected.");
                    graphsApplication();
                    break;
                case 4:
                    System.out.println("Thank you for using Algo Application!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}