import java.util.Scanner;

public class InputOutputExample {
    public static void main(String[] args) {
        // Creating Scanner object for input
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume the newline left in buffer

        System.out.print("Enter your height in meters: ");
        double height = scanner.nextDouble();
        scanner.nextLine(); // Consume the newline left in buffer

        // Output using different methods
        System.out.println("\n--- User Information ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height + " meters");

        // Type casting example
        int intHeight = (int) (height * 100); // Convert to centimeters as int
        System.out.println("Height in cm (cast to int): " + intHeight);

        // Close scanner
        scanner.close();
    }
}