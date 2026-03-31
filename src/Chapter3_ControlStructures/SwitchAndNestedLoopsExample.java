public class SwitchAndNestedLoopsExample {
    public static void main(String[] args) {
        // Switch statement
        System.out.println("=== Switch Statement ===");
        int day = 3;
        String dayName;

        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day";
                break;
        }
        System.out.println("Day " + day + " is " + dayName);

        // Switch with strings (Java 7+)
        String fruit = "apple";
        switch (fruit) {
            case "apple":
                System.out.println("It's a red fruit.");
                break;
            case "banana":
                System.out.println("It's a yellow fruit.");
                break;
            default:
                System.out.println("Unknown fruit.");
        }

        // Nested loops
        System.out.println("\n=== Nested Loops ===");
        System.out.println("Multiplication Table:");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(i * j + "\t");
            }
            System.out.println();
        }

        // Nested loops with labels (for breaking out of outer loop)
        System.out.println("\n=== Nested Loops with Labels ===");
        outer: for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("Breaking out of outer loop at i=" + i + ", j=" + j);
                    break outer;
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }

        // Enhanced for loop with arrays
        System.out.println("\n=== Enhanced For Loop ===");
        int[] numbers = {1, 2, 3, 4, 5};
        for (int num : numbers) {
            System.out.println("Number: " + num);
        }
    }
}