package Recursions;

public class fibonacci {

	public static void main(String[] args) {
		
		int count = 10; // Number of terms to display
        System.out.println("Fibonacci series up to " + count + " terms:");
        for (int i = 0; i < count; i++) {
            System.out.print(fibonacci(i) + " ");
        }
	

	}
	
	public static int fibonacci(int n) {
        if (n <= 1) {
            return n; // Base case: F(0) = 0, F(1) = 1
        }
        return fibonacci(n - 1) + fibonacci(n - 2); // Recursive step
    }

}
