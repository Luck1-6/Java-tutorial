import java.util.*;

public class BitManipulationProblems {
    public static void main(String[] args) {
        // Single Number
        System.out.println("=== Single Number ===");
        int[] nums1 = {2, 2, 1};
        int[] nums2 = {4, 1, 2, 1, 2};
        System.out.println("Single number in [2,2,1]: " + singleNumber(nums1));
        System.out.println("Single number in [4,1,2,1,2]: " + singleNumber(nums2));

        // Single Number II
        System.out.println("\n=== Single Number II ===");
        int[] nums3 = {0, 1, 0, 1, 0, 1, 99};
        System.out.println("Number appearing once: " + singleNumberII(nums3));

        // Single Number III
        System.out.println("\n=== Single Number III ===");
        int[] nums4 = {1, 2, 1, 3, 2, 5};
        int[] result = singleNumberIII(nums4);
        System.out.println("Two numbers appearing once: [" + result[0] + ", " + result[1] + "]");

        // Number of 1 Bits
        System.out.println("\n=== Number of 1 Bits ===");
        int n1 = 11; // 1011 in binary
        int n2 = 128; // 10000000 in binary
        System.out.println("Number of 1 bits in " + n1 + ": " + hammingWeight(n1));
        System.out.println("Number of 1 bits in " + n2 + ": " + hammingWeight(n2));

        // Reverse Bits
        System.out.println("\n=== Reverse Bits ===");
        int num = 43261596; // 00000010100101000001111010011100
        System.out.println("Reversed bits: " + reverseBits(num));

        // Power of Two
        System.out.println("\n=== Power of Two ===");
        System.out.println("16 is power of 2: " + isPowerOfTwo(16));
        System.out.println("18 is power of 2: " + isPowerOfTwo(18));
        System.out.println("1 is power of 2: " + isPowerOfTwo(1));
        System.out.println("0 is power of 2: " + isPowerOfTwo(0));

        // Bitwise AND of Numbers Range
        System.out.println("\n=== Bitwise AND of Numbers Range ===");
        System.out.println("Bitwise AND of range [5,7]: " + rangeBitwiseAnd(5, 7));
        System.out.println("Bitwise AND of range [0,1]: " + rangeBitwiseAnd(0, 1));

        // Counting Bits
        System.out.println("\n=== Counting Bits ===");
        int[] bits = countBits(5);
        System.out.println("Bits count up to 5: " + Arrays.toString(bits));

        // Subsets (Bit Manipulation)
        System.out.println("\n=== Subsets using Bit Manipulation ===");
        int[] set = {1, 2, 3};
        List<List<Integer>> subsets = subsets(set);
        System.out.println("All subsets: " + subsets);

        // Missing Number
        System.out.println("\n=== Missing Number ===");
        int[] missingArr = {3, 0, 1};
        System.out.println("Missing number: " + missingNumber(missingArr));

        // Maximum XOR of Two Numbers in Array
        System.out.println("\n=== Maximum XOR of Two Numbers ===");
        int[] xorArr = {3, 10, 5, 25, 2, 8};
        System.out.println("Maximum XOR: " + findMaximumXOR(xorArr));
    }

    // Single Number - XOR approach
    public static int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }

    // Single Number II - Number appearing once, others appear 3 times
    public static int singleNumberII(int[] nums) {
        int ones = 0, twos = 0;

        for (int num : nums) {
            ones = (ones ^ num) & ~twos;
            twos = (twos ^ num) & ~ones;
        }

        return ones;
    }

    // Single Number III - Two numbers appear once, others twice
    public static int[] singleNumberIII(int[] nums) {
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }

        // Find rightmost set bit
        int rightmostSetBit = xor & -xor;

        int num1 = 0, num2 = 0;
        for (int num : nums) {
            if ((num & rightmostSetBit) != 0) {
                num1 ^= num;
            } else {
                num2 ^= num;
            }
        }

        return new int[]{num1, num2};
    }

    // Number of 1 Bits (Hamming Weight)
    public static int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            count += n & 1;
            n >>>= 1; // Unsigned right shift
        }
        return count;
    }

    // Reverse Bits
    public static int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result = (result << 1) | (n & 1);
            n >>>= 1;
        }
        return result;
    }

    // Power of Two
    public static boolean isPowerOfTwo(int n) {
        if (n <= 0) return false;
        return (n & (n - 1)) == 0;
    }

    // Bitwise AND of Numbers Range
    public static int rangeBitwiseAnd(int left, int right) {
        int shift = 0;
        while (left < right) {
            left >>= 1;
            right >>= 1;
            shift++;
        }
        return left << shift;
    }

    // Counting Bits
    public static int[] countBits(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i >> 1] + (i & 1);
        }
        return dp;
    }

    // Subsets using Bit Manipulation
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        int totalSubsets = 1 << n; // 2^n

        for (int i = 0; i < totalSubsets; i++) {
            List<Integer> subset = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                if ((i & (1 << j)) != 0) {
                    subset.add(nums[j]);
                }
            }
            result.add(subset);
        }

        return result;
    }

    // Missing Number - XOR approach
    public static int missingNumber(int[] nums) {
        int n = nums.length;
        int xor = 0;

        // XOR all numbers from 0 to n
        for (int i = 0; i <= n; i++) {
            xor ^= i;
        }

        // XOR with all elements in array
        for (int num : nums) {
            xor ^= num;
        }

        return xor;
    }

    // Maximum XOR of Two Numbers in Array - Trie approach
    public static int findMaximumXOR(int[] nums) {
        TrieNode root = new TrieNode();
        int maxXOR = 0;

        // Insert all numbers into trie
        for (int num : nums) {
            insert(root, num);
        }

        // For each number, find the maximum XOR
        for (int num : nums) {
            maxXOR = Math.max(maxXOR, findMaxXOR(root, num));
        }

        return maxXOR;
    }

    static class TrieNode {
        TrieNode[] children = new TrieNode[2];
    }

    private static void insert(TrieNode root, int num) {
        TrieNode node = root;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (node.children[bit] == null) {
                node.children[bit] = new TrieNode();
            }
            node = node.children[bit];
        }
    }

    private static int findMaxXOR(TrieNode root, int num) {
        TrieNode node = root;
        int xor = 0;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            int oppositeBit = 1 - bit;

            if (node.children[oppositeBit] != null) {
                xor |= (1 << i);
                node = node.children[oppositeBit];
            } else if (node.children[bit] != null) {
                node = node.children[bit];
            } else {
                return xor;
            }
        }
        return xor;
    }
}