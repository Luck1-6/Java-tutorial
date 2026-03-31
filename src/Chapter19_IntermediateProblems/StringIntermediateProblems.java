import java.util.*;

public class StringIntermediateProblems {
    public static void main(String[] args) {
        // Longest Substring Without Repeating Characters
        System.out.println("=== Longest Substring Without Repeating Characters ===");
        String s1 = "abcabcbb";
        System.out.println("String: " + s1);
        System.out.println("Length of longest substring: " + lengthOfLongestSubstring(s1));

        String s2 = "bbbbb";
        System.out.println("String: " + s2);
        System.out.println("Length of longest substring: " + lengthOfLongestSubstring(s2));

        // Group Anagrams (Advanced)
        System.out.println("\n=== Group Anagrams ===");
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println("Strings: " + Arrays.toString(strs));
        List<List<String>> grouped = groupAnagrams(strs);
        System.out.println("Grouped anagrams: " + grouped);

        // Minimum Window Substring
        System.out.println("\n=== Minimum Window Substring ===");
        String s = "ADOBECODEBANC";
        String t = "ABC";
        System.out.println("String: " + s);
        System.out.println("Pattern: " + t);
        System.out.println("Minimum window: " + minWindow(s, t));

        // Valid Parentheses (Advanced)
        System.out.println("\n=== Valid Parentheses (Advanced) ===");
        String expr1 = "({[]})";
        String expr2 = "([)]";
        String expr3 = "{[()()]}";
        System.out.println(expr1 + " is valid: " + isValidAdvanced(expr1));
        System.out.println(expr2 + " is valid: " + isValidAdvanced(expr2));
        System.out.println(expr3 + " is valid: " + isValidAdvanced(expr3));

        // String to Integer (atoi)
        System.out.println("\n=== String to Integer (atoi) ===");
        String numStr1 = "42";
        String numStr2 = "   -42";
        String numStr3 = "4193 with words";
        String numStr4 = "words and 987";
        System.out.println("\"" + numStr1 + "\" -> " + myAtoi(numStr1));
        System.out.println("\"" + numStr2 + "\" -> " + myAtoi(numStr2));
        System.out.println("\"" + numStr3 + "\" -> " + myAtoi(numStr3));
        System.out.println("\"" + numStr4 + "\" -> " + myAtoi(numStr4));
    }

    // Longest Substring Without Repeating Characters - Sliding Window
    public static int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    // Group Anagrams - Using character count as key
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String sortedStr = new String(charArray);

            if (!map.containsKey(sortedStr)) {
                map.put(sortedStr, new ArrayList<>());
            }
            map.get(sortedStr).add(str);
        }

        return new ArrayList<>(map.values());
    }

    // Minimum Window Substring - Sliding Window
    public static String minWindow(String s, String t) {
        if (s.length() == 0 || t.length() == 0) return "";

        // Frequency map for characters in t
        Map<Character, Integer> targetFreq = new HashMap<>();
        for (char c : t.toCharArray()) {
            targetFreq.put(c, targetFreq.getOrDefault(c, 0) + 1);
        }

        // Frequency map for current window
        Map<Character, Integer> windowFreq = new HashMap<>();

        int required = targetFreq.size();
        int formed = 0;
        int left = 0;
        int minLength = Integer.MAX_VALUE;
        int minLeft = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            windowFreq.put(c, windowFreq.getOrDefault(c, 0) + 1);

            if (targetFreq.containsKey(c) && windowFreq.get(c).intValue() == targetFreq.get(c).intValue()) {
                formed++;
            }

            // Try to shrink the window from left
            while (left <= right && formed == required) {
                // Update minimum window
                if (right - left + 1 < minLength) {
                    minLength = right - left + 1;
                    minLeft = left;
                }

                char leftChar = s.charAt(left);
                windowFreq.put(leftChar, windowFreq.get(leftChar) - 1);

                if (targetFreq.containsKey(leftChar) && windowFreq.get(leftChar) < targetFreq.get(leftChar)) {
                    formed--;
                }

                left++;
            }
        }

        return minLength == Integer.MAX_VALUE ? "" : s.substring(minLeft, minLeft + minLength);
    }

    // Valid Parentheses (Advanced) - Multiple types
    public static boolean isValidAdvanced(String s) {
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> mapping = new HashMap<>();
        mapping.put(')', '(');
        mapping.put('}', '{');
        mapping.put(']', '[');

        for (char c : s.toCharArray()) {
            if (mapping.containsKey(c)) {
                char topElement = stack.isEmpty() ? '#' : stack.pop();
                if (topElement != mapping.get(c)) {
                    return false;
                }
            } else {
                stack.push(c);
            }
        }

        return stack.isEmpty();
    }

    // String to Integer (atoi)
    public static int myAtoi(String s) {
        if (s == null || s.length() == 0) return 0;

        int i = 0;
        int sign = 1;
        int result = 0;
        int maxDiv10 = Integer.MAX_VALUE / 10;

        // Skip leading whitespaces
        while (i < s.length() && s.charAt(i) == ' ') {
            i++;
        }

        // Check for sign
        if (i < s.length() && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            sign = (s.charAt(i) == '-') ? -1 : 1;
            i++;
        }

        // Convert digits
        while (i < s.length() && Character.isDigit(s.charAt(i))) {
            int digit = s.charAt(i) - '0';

            // Check for overflow
            if (result > maxDiv10 || (result == maxDiv10 && digit > 7)) {
                return (sign == 1) ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            i++;
        }

        return result * sign;
    }
}