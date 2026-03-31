public class MethodsExample {
    public static void main(String[] args) {
        // Call a method without parameters
        greet();

        // Call a method with parameters
        int sum = add(5, 3);
        System.out.println("Sum: " + sum);

        // Call a method with return value
        double area = calculateArea(5.0, 3.0);
        System.out.println("Area: " + area);
    }

    // Method without parameters and return value
    public static void greet() {
        System.out.println("Hello from greet method!");
    }

    // Method with parameters and return value
    public static int add(int a, int b) {
        return a + b;
    }

    // Method with parameters and return value (double)
    public static double calculateArea(double length, double width) {
        return length * width;
    }
}