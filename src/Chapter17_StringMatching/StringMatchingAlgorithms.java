import java.util.*;

public class StringMatchingAlgorithms {
    public static void main(String[] args) {
        String text = "ABABDABACDABABCABAB";
        String pattern = "ABABCABAB";

        System.out.println("Text: " + text);
        System.out.println("Pattern: " + pattern);
        System.out.println();

        // Naive String Matching
        System.out.println("=== Naive String Matching ===");
        List<Integer> naiveResult = naiveStringMatch(text, pattern);
        System.out.println("Matches found at positions: " + naiveResult);

        // KMP Algorithm
        System.out.println("\n=== KMP Algorithm ===");
        List<Integer> kmpResult = kmpStringMatch(text, pattern);
        System.out.println("Matches found at positions: " + kmpResult);

        // Rabin-Karp Algorithm
        System.out.println("\n=== Rabin-Karp Algorithm ===");
        List<Integer> rabinKarpResult = rabinKarpStringMatch(text, pattern);
        System.out.println("Matches found at positions: " + rabinKarpResult);

        // Z-Algorithm
        System.out.println("\n=== Z-Algorithm ===");
        String zText = pattern + "$" + text;
        int[] zArray = zAlgorithm(zText);
        System.out.println("Z-Array for pattern matching:");
        for (int i = pattern.length() + 1; i < zArray.length; i++) {
            if (zArray[i] == pattern.length()) {
                System.out.println("Match found at position: " + (i - pattern.length() - 1));
            }
        }

        // Longest Common Prefix
        System.out.println("\n=== Longest Common Prefix ===");
        String[] strs = {"flower", "flow", "flight"};
        System.out.println("Strings: " + Arrays.toString(strs));
        System.out.println("LCP: " + longestCommonPrefix(strs));

        // String Permutations
        System.out.println("\n=== String Permutations ===");
        String str = "ABC";
        System.out.println("Permutations of " + str + ":");
        printPermutations(str, "");
    }

    // Naive String Matching - O((n-m+1)*m)
    public static List<Integer> naiveStringMatch(String text, String pattern) {
        List<Integer> result = new ArrayList<>();
        int n = text.length();
        int m = pattern.length();

        for (int i = 0; i <= n - m; i++) {
            int j;
            for (j = 0; j < m; j++) {
                if (text.charAt(i + j) != pattern.charAt(j)) {
                    break;
                }
            }
            if (j == m) {
                result.add(i);
            }
        }

        return result;
    }

    // KMP Algorithm - O(n + m)
    public static List<Integer> kmpStringMatch(String text, String pattern) {
        List<Integer> result = new ArrayList<>();
        int[] lps = computeLPSArray(pattern);
        int n = text.length();
        int m = pattern.length();
        int i = 0, j = 0;

        while (i < n) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }

            if (j == m) {
                result.add(i - j);
                j = lps[j - 1];
            } else if (i < n && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return result;
    }

    // Compute LPS array for KMP
    private static int[] computeLPSArray(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }

    // Rabin-Karp Algorithm - Average O(n + m), Worst O((n-m+1)*m)
    public static List<Integer> rabinKarpStringMatch(String text, String pattern) {
        List<Integer> result = new ArrayList<>();
        int n = text.length();
        int m = pattern.length();
        int prime = 101; // A prime number
        int d = 256; // Number of characters in input alphabet

        int patternHash = 0;
        int textHash = 0;
        int h = 1;

        // Calculate h = d^(m-1) % prime
        for (int i = 0; i < m - 1; i++) {
            h = (h * d) % prime;
        }

        // Calculate initial hash values
        for (int i = 0; i < m; i++) {
            patternHash = (d * patternHash + pattern.charAt(i)) % prime;
            textHash = (d * textHash + text.charAt(i)) % prime;
        }

        // Slide the pattern over text
        for (int i = 0; i <= n - m; i++) {
            if (patternHash == textHash) {
                // Check for spurious hits
                boolean match = true;
                for (int j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    result.add(i);
                }
            }

            // Calculate hash for next window
            if (i < n - m) {
                textHash = (d * (textHash - text.charAt(i) * h) + text.charAt(i + m)) % prime;
                if (textHash < 0) {
                    textHash += prime;
                }
            }
        }

        return result;
    }

    // Z-Algorithm - O(n + m)
    public static int[] zAlgorithm(String s) {
        int n = s.length();
        int[] z = new int[n];
        int l = 0, r = 0;

        for (int i = 1; i < n; i++) {
            if (i < r) {
                z[i] = Math.min(r - i, z[i - l]);
            }

            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) {
                z[i]++;
            }

            if (i + z[i] > r) {
                l = i;
                r = i + z[i];
            }
        }

        return z;
    }

    // Longest Common Prefix
    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            while (strs[i].indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) return "";
            }
        }

        return prefix;
    }

    // Print all permutations of a string
    public static void printPermutations(String str, String ans) {
        if (str.length() == 0) {
            System.out.println(ans);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            String ros = str.substring(0, i) + str.substring(i + 1);
            printPermutations(ros, ans + ch);
        }
    }
}