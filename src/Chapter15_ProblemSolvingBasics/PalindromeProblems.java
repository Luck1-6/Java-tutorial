public class PalindromeProblems {
    public static void main(String[] args) {
        // String Palindrome
        String str1 = "radar";
        String str2 = "hello";

        System.out.println("=== String Palindrome ===");
        System.out.println("\"" + str1 + "\" is palindrome: " + isPalindrome(str1));
        System.out.println("\"" + str2 + "\" is palindrome: " + isPalindrome(str2));

        // Number Palindrome
        int num1 = 121;
        int num2 = 123;

        System.out.println("\n=== Number Palindrome ===");
        System.out.println(num1 + " is palindrome: " + isPalindrome(num1));
        System.out.println(num2 + " is palindrome: " + isPalindrome(num2));
    }

    // String Palindrome Check
    public static boolean isPalindrome(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Number Palindrome Check
    public static boolean isPalindrome(int num) {
        if (num < 0) {
            return false; // Negative numbers are not palindromes
        }

        int original = num;
        int reversed = 0;

        while (num > 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }

        return original == reversed;
    }
}