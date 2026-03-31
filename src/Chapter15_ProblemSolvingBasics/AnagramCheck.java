import java.util.Arrays;

public class AnagramCheck {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";
        String str3 = "hello";
        String str4 = "world";

        System.out.println("=== Anagram Check ===");
        System.out.println("\"" + str1 + "\" and \"" + str2 + "\" are anagrams: " + isAnagram(str1, str2));
        System.out.println("\"" + str3 + "\" and \"" + str4 + "\" are anagrams: " + isAnagram(str3, str4));

        // Group Anagrams
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println("\n=== Group Anagrams ===");
        java.util.List<java.util.List<String>> groups = groupAnagrams(strs);
        for (java.util.List<String> group : groups) {
            System.out.println(group);
        }
    }

    // Method 1: Sort and Compare - O(n log n)
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();

        Arrays.sort(sChars);
        Arrays.sort(tChars);

        return Arrays.equals(sChars, tChars);
    }

    // Method 2: Frequency Count - O(n)
    public static boolean isAnagramFrequency(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] count = new int[26]; // Assuming lowercase English letters

        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        for (char c : t.toCharArray()) {
            count[c - 'a']--;
        }

        for (int num : count) {
            if (num != 0) {
                return false;
            }
        }

        return true;
    }

    // Group Anagrams
    public static java.util.List<java.util.List<String>> groupAnagrams(String[] strs) {
        java.util.Map<String, java.util.List<String>> map = new java.util.HashMap<>();

        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            if (!map.containsKey(key)) {
                map.put(key, new java.util.ArrayList<>());
            }
            map.get(key).add(str);
        }

        return new java.util.ArrayList<>(map.values());
    }
}