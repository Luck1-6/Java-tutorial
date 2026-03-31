public class HelloWorld {
    public static void main(String[] args) {
        // Declare a variable to store a message
        String message = "Hello, World!";
        // Print the message to the console
        System.out.println(message);

        // Declare an integer variable
        int number = 42;
        System.out.println("The number is: " + number);

        // Declare a double (floating-point) variable
        double pi = 3.14159;
        System.out.println("Pi is approximately: " + pi);

        // If-else statement
        if (number > 40) {
            System.out.println("The number is greater than 40.");
        } else {
            System.out.println("The number is not greater than 40.");
        }

        // For loop
        System.out.println("Counting from 1 to 5:");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // Call a custom method
        greetUser("Java Beginner");

        // Create an object of Person class
        Person person = new Person("Alice", 25);
        person.displayInfo();
    }

    // A simple method that takes a parameter
    public static void greetUser(String name) {
        System.out.println("Hello, " + name + "! Welcome to Java.");
    }
}