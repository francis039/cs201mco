package graphsAlgo;
import java.util.*;

public class adjacencyListAlgo {

    public void getAdjacencyList(int n, ArrayList<ArrayList<Integer>> graph) {

        System.out.println("\nAdjacency List:");
        for (int i = 0; i < n; i++) {
            System.out.print(i + " -> ");
            for (int neighbor : graph.get(i)) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }
}