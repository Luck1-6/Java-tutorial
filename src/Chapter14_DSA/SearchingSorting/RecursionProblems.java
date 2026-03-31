public class RecursionProblems {
    public static void main(String[] args) {
        System.out.println("=== Recursion Problems ===");

        // Factorial
        System.out.println("Factorial of 5: " + factorial(5));

        // Fibonacci
        System.out.println("Fibonacci of 8: " + fibonacci(8));

        // Sum of digits
        System.out.println("Sum of digits of 12345: " + sumOfDigits(12345));

        // Power function
        System.out.println("2^10: " + power(2, 10));

        // Reverse string
        System.out.println("Reverse of 'hello': " + reverseString("hello"));

        // Check palindrome
        System.out.println("Is 'radar' palindrome? " + isPalindrome("radar"));
        System.out.println("Is 'hello' palindrome? " + isPalindrome("hello"));

        // Tower of Hanoi
        System.out.println("\nTower of Hanoi (3 disks):");
        towerOfHanoi(3, 'A', 'C', 'B');

        // Print pattern
        System.out.println("\nPattern:");
        printPattern(5);
    }

    // Factorial
    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    // Fibonacci
    public static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Sum of digits
    public static int sumOfDigits(int n) {
        if (n == 0) return 0;
        return (n % 10) + sumOfDigits(n / 10);
    }

    // Power function
    public static int power(int base, int exp) {
        if (exp == 0) return 1;
        return base * power(base, exp - 1);
    }

    // Reverse string
    public static String reverseString(String str) {
        if (str.isEmpty()) return str;
        return reverseString(str.substring(1)) + str.charAt(0);
    }

    // Check palindrome
    public static boolean isPalindrome(String str) {
        if (str.length() <= 1) return true;
        if (str.charAt(0) != str.charAt(str.length() - 1)) return false;
        return isPalindrome(str.substring(1, str.length() - 1));
    }

    // Tower of Hanoi
    public static void towerOfHanoi(int n, char fromRod, char toRod, char auxRod) {
        if (n == 1) {
            System.out.println("Move disk 1 from " + fromRod + " to " + toRod);
            return;
        }
        towerOfHanoi(n - 1, fromRod, auxRod, toRod);
        System.out.println("Move disk " + n + " from " + fromRod + " to " + toRod);
        towerOfHanoi(n - 1, auxRod, toRod, fromRod);
    }

    // Print pattern
    public static void printPattern(int n) {
        if (n > 0) {
            printPattern(n - 1);
            for (int i = 0; i < n; i++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}