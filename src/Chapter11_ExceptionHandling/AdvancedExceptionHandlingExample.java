public class AdvancedExceptionHandlingExample {
    public static void main(String[] args) {
        // Checked vs Unchecked exceptions
        System.out.println("=== Checked vs Unchecked Exceptions ===");

        // Unchecked exception (RuntimeException)
        try {
            int result = divide(10, 0);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException (Unchecked): " + e.getMessage());
        }

        // Checked exception (must be handled or declared)
        try {
            readFile("nonexistent.txt");
        } catch (java.io.FileNotFoundException e) {
            System.out.println("FileNotFoundException (Checked): " + e.getMessage());
        }

        // Multiple catch blocks
        System.out.println("\n=== Multiple Catch Blocks ===");
        try {
            String str = null;
            System.out.println(str.length());  // NullPointerException

            int[] arr = new int[2];
            arr[5] = 10;  // ArrayIndexOutOfBoundsException
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("General Exception: " + e.getMessage());
        }

        // Finally block
        System.out.println("\n=== Finally Block ===");
        try {
            System.out.println("In try block");
            throw new RuntimeException("Test exception");
        } catch (RuntimeException e) {
            System.out.println("In catch block: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes");
        }

        // Try-with-resources (automatic resource management)
        System.out.println("\n=== Try-with-Resources ===");
        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int num = scanner.nextInt();
            System.out.println("You entered: " + num);
        } catch (Exception e) {
            System.out.println("Exception in try-with-resources: " + e.getMessage());
        }
        // Scanner is automatically closed here
    }

    // Method that throws unchecked exception
    public static int divide(int a, int b) {
        return a / b;
    }

    // Method that throws checked exception
    public static void readFile(String filename) throws java.io.FileNotFoundException {
        java.io.FileReader fr = new java.io.FileReader(filename);
    }
}