import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class RegexExample {
    public static void main(String[] args) {
        // 1. Basic Pattern Matching
        System.out.println("=== Basic Pattern Matching ===");
        String text = "The quick brown fox jumps over the lazy dog";
        String pattern = "fox";

        boolean contains = text.contains(pattern);
        System.out.println("Contains 'fox': " + contains);

        int index = text.indexOf(pattern);
        System.out.println("Index of 'fox': " + index);

        // 2. Using Pattern and Matcher
        System.out.println("\n=== Using Pattern and Matcher ===");
        Pattern p = Pattern.compile("\\b\\w{4}\\b"); // Words with exactly 4 letters
        Matcher m = p.matcher(text);

        System.out.println("Words with exactly 4 letters:");
        while (m.find()) {
            System.out.println("  " + m.group());
        }

        // 3. Common Regex Patterns
        System.out.println("\n=== Common Regex Patterns ===");
        String email = "user@example.com";
        String phone = "(123) 456-7890";
        String date = "2023-12-25";

        // Email pattern (simple)
        Pattern emailPattern = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
        System.out.println("Valid email: " + emailPattern.matcher(email).matches());

        // Phone pattern
        Pattern phonePattern = Pattern.compile("\\(\\d{3}\\) \\d{3}-\\d{4}");
        System.out.println("Valid phone: " + phonePattern.matcher(phone).matches());

        // Date pattern (YYYY-MM-DD)
        Pattern datePattern = Pattern.compile("\\d{4}-\\d{2}-\\d{2}");
        System.out.println("Valid date: " + datePattern.matcher(date).matches());

        // 4. String Replacement with Regex
        System.out.println("\n=== String Replacement with Regex ===");
        String messyText = "Hello,   world!   How are you?";
        String cleaned = messyText.replaceAll("\\s+", " "); // Replace multiple spaces with single space
        System.out.println("Original: '" + messyText + "'");
        System.out.println("Cleaned: '" + cleaned + "'");

        // Replace digits with X
        String withDigits = "My phone is 123-456-7890";
        String masked = withDigits.replaceAll("\\d", "X");
        System.out.println("Masked: " + masked);

        // 5. Splitting with Regex
        System.out.println("\n=== Splitting with Regex ===");
        String csv = "apple,banana,  orange , grape";
        String[] fruits = csv.split("\\s*,\\s*"); // Split on comma with optional spaces
        System.out.println("Fruits:");
        for (String fruit : fruits) {
            System.out.println("  " + fruit);
        }

        // 6. Groups and Capturing
        System.out.println("\n=== Groups and Capturing ===");
        String logEntry = "2023-12-25 10:30:45 INFO Application started";
        Pattern logPattern = Pattern.compile("(\\d{4}-\\d{2}-\\d{2}) (\\d{2}:\\d{2}:\\d{2}) (\\w+) (.+)");
        Matcher logMatcher = logPattern.matcher(logEntry);

        if (logMatcher.matches()) {
            System.out.println("Date: " + logMatcher.group(1));
            System.out.println("Time: " + logMatcher.group(2));
            System.out.println("Level: " + logMatcher.group(3));
            System.out.println("Message: " + logMatcher.group(4));
        }
    }
}