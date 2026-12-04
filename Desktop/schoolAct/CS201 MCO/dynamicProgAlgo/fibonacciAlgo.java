package dynamicProgAlgo;
public class fibonacciAlgo {

    public void getFibonacci(int n) {
        
        if (n < 0) {
            System.out.println("Accept only positive number.");
        } else {
            int sum = 0;
            System.out.print("Fibonacci sequence: ");
            for (int i = 0; i <= n; i++) {
                int value = fibonacci(i);

                System.out.print(value + " ");

                sum += value;
            }
            System.out.println();

            System.out.println("Result: " + fibonacci(n));
            System.out.println("Sum of sequence: " + sum);
        }
    }
    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}