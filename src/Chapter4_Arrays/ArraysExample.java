public class ArraysExample {
    public static void main(String[] args) {
        // Declare and initialize an array
        int[] numbers = {1, 2, 3, 4, 5};

        // Access array elements
        System.out.println("Array Elements:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Element at index " + i + ": " + numbers[i]);
        }

        // Modify an array element
        numbers[2] = 10;
        System.out.println("\nAfter modifying index 2:");
        System.out.println("Element at index 2: " + numbers[2]);

        // String array
        String[] fruits = {"Apple", "Banana", "Orange"};
        System.out.println("\nString Array:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}