public class MethodOverloadingRecursionExample {
    public static void main(String[] args) {
        // Method Overloading
        System.out.println("=== Method Overloading ===");

        System.out.println("add(int, int): " + add(5, 3));
        System.out.println("add(double, double): " + add(5.5, 3.2));
        System.out.println("add(int, int, int): " + add(1, 2, 3));
        System.out.println("add(String, String): " + add("Hello", " World"));

        // Recursion
        System.out.println("\n=== Recursion ===");

        System.out.println("Factorial of 5: " + factorial(5));
        System.out.println("Fibonacci of 8: " + fibonacci(8));

        // Recursive vs Iterative
        System.out.println("\n=== Recursive vs Iterative ===");
        int n = 10;
        System.out.println("Sum recursive (1 to " + n + "): " + sumRecursive(n));
        System.out.println("Sum iterative (1 to " + n + "): " + sumIterative(n));
    }

    // Method Overloading examples
    public static int add(int a, int b) {
        return a + b;
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static String add(String a, String b) {
        return a + b;
    }

    // Recursive methods
    public static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Recursive sum
    public static int sumRecursive(int n) {
        if (n <= 0) {
            return 0;
        }
        return n + sumRecursive(n - 1);
    }

    // Iterative sum
    public static int sumIterative(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }
}