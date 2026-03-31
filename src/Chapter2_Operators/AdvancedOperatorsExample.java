public class AdvancedOperatorsExample {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        // Bitwise operators
        System.out.println("=== Bitwise Operators ===");
        System.out.println("a & b (AND): " + (a & b));   // 1010 & 0101 = 0000
        System.out.println("a | b (OR): " + (a | b));    // 1010 | 0101 = 1111
        System.out.println("a ^ b (XOR): " + (a ^ b));   // 1010 ^ 0101 = 1111
        System.out.println("~a (NOT): " + (~a));         // ~1010 = ...11110101 (two's complement)
        System.out.println("a << 1 (Left shift): " + (a << 1));  // 1010 << 1 = 10100
        System.out.println("a >> 1 (Right shift): " + (a >> 1)); // 1010 >> 1 = 0101

        // Ternary operator
        System.out.println("\n=== Ternary Operator ===");
        int max = (a > b) ? a : b;
        System.out.println("Maximum of " + a + " and " + b + " is: " + max);

        String result = (a % 2 == 0) ? "even" : "odd";
        System.out.println(a + " is " + result);

        // Assignment operators
        System.out.println("\n=== Assignment Operators ===");
        int x = 10;
        System.out.println("Initial x: " + x);
        x += 5;  // x = x + 5
        System.out.println("After x += 5: " + x);
        x *= 2;  // x = x * 2
        System.out.println("After x *= 2: " + x);
        x %= 7;  // x = x % 7
        System.out.println("After x %= 7: " + x);

        // Increment/Decrement operators
        System.out.println("\n=== Increment/Decrement Operators ===");
        int y = 5;
        System.out.println("y: " + y);
        System.out.println("y++: " + (y++));  // Post-increment
        System.out.println("After post-increment, y: " + y);
        System.out.println("++y: " + (++y));  // Pre-increment
        System.out.println("After pre-increment, y: " + y);
    }
}