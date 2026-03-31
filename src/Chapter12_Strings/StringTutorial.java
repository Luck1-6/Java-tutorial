public class StringTutorial {
    public static void main(String[] args) {
        // 1. Creating Strings
        System.out.println("=== 1. Creating Strings ===");

        // String literal (stored in String pool)
        String str1 = "Hello";
        System.out.println("String literal: " + str1);

        // Using new keyword (creates new object in heap)
        String str2 = new String("World");
        System.out.println("Using new: " + str2);

        // From character array
        char[] chars = {'J', 'a', 'v', 'a'};
        String str3 = new String(chars);
        System.out.println("From char array: " + str3);

        // 2. String Immutability
        System.out.println("\n=== 2. String Immutability ===");
        String original = "Hello";
        System.out.println("Original: " + original);
        String modified = original.concat(" World"); // Creates new string
        System.out.println("After concat: " + original); // Original unchanged
        System.out.println("New string: " + modified);

        // 3. Common String Methods
        System.out.println("\n=== 3. Common String Methods ===");
        String text = "Hello, Java World!";

        System.out.println("Length: " + text.length());
        System.out.println("Character at index 7: " + text.charAt(7));
        System.out.println("Substring (7, 11): " + text.substring(7, 11));
        System.out.println("Index of 'Java': " + text.indexOf("Java"));
        System.out.println("Contains 'World': " + text.contains("World"));
        System.out.println("Starts with 'Hello': " + text.startsWith("Hello"));
        System.out.println("Ends with 'World!': " + text.endsWith("World!"));
        System.out.println("Replace 'Java' with 'Python': " + text.replace("Java", "Python"));
        System.out.println("To uppercase: " + text.toUpperCase());
        System.out.println("To lowercase: " + text.toLowerCase());
        System.out.println("Trim: '" + "  Hello  ".trim() + "'");

        // 4. String Concatenation
        System.out.println("\n=== 4. String Concatenation ===");
        String first = "Java";
        String second = "Programming";

        // Using + operator
        String result1 = first + " " + second;
        System.out.println("Using +: " + result1);

        // Using concat() method
        String result2 = first.concat(" ").concat(second);
        System.out.println("Using concat(): " + result2);

        // Using StringBuilder (more efficient for multiple concatenations)
        StringBuilder sb = new StringBuilder();
        sb.append(first).append(" ").append(second);
        String result3 = sb.toString();
        System.out.println("Using StringBuilder: " + result3);

        // 5. String Comparison
        System.out.println("\n=== 5. String Comparison ===");
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");

        System.out.println("s1 == s2: " + (s1 == s2)); // true (same reference)
        System.out.println("s1 == s3: " + (s1 == s3)); // false (different objects)
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // true (same content)
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // true (same content)
        System.out.println("s1.equalsIgnoreCase('HELLO'): " + s1.equalsIgnoreCase("HELLO"));

        // 6. String Splitting and Joining
        System.out.println("\n=== 6. String Splitting and Joining ===");
        String sentence = "Java is a powerful programming language";
        String[] words = sentence.split(" ");
        System.out.println("Split result:");
        for (String word : words) {
            System.out.println("  " + word);
        }

        // Joining back
        String joined = String.join(" ", words);
        System.out.println("Joined back: " + joined);

        // 7. String Formatting
        System.out.println("\n=== 7. String Formatting ===");
        String name = "Alice";
        int age = 25;
        double salary = 50000.50;

        // Using String.format()
        String formatted = String.format("Name: %s, Age: %d, Salary: %.2f", name, age, salary);
        System.out.println("Formatted: " + formatted);

        // Using printf() (similar to System.out.printf)
        System.out.printf("Name: %s, Age: %d, Salary: %.2f%n", name, age, salary);
    }
}