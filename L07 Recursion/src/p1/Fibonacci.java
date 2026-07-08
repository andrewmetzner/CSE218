package p1;

public class Fibonacci {
    public static void main(String[] args) {
        int n = 5;
        System.out.println("Fibonacci of " + n + " is: " + fib(n));
    }

    public static int fib(int n) {
        // Base cases: F(0) = 0, F(1) = 1
        if (n <= 1) {
            return n;
        }
        // Recursive call
        return fib(n - 1) + fib(n - 2);
    }
}