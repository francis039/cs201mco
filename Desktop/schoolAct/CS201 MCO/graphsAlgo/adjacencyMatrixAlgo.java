package graphsAlgo;
public class adjacencyMatrixAlgo {

    public void getAdjacencyMatrix(int n, int matrix[][]) {

        System.out.println("\nAdjacency Matrix:");
        System.out.print("   ");
        for (int i = 0; i < n; i++) {
            System.out.print(i + " ");
        }

        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.print(i + ": ");
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}