import java.util.Arrays;
import java.util.ArrayList;

public class ArrayManipulationProblems {
    public static void main(String[] args) {
        // Remove Duplicates from Sorted Array
        int[] nums1 = {1, 1, 2, 2, 3, 4, 4, 5};
        System.out.println("=== Remove Duplicates from Sorted Array ===");
        System.out.println("Original: " + Arrays.toString(nums1));
        int newLength = removeDuplicates(nums1);
        System.out.println("After removing duplicates, length: " + newLength);
        System.out.println("Array: " + Arrays.toString(Arrays.copyOf(nums1, newLength)));

        // Move Zeros to End
        int[] nums2 = {0, 1, 0, 3, 12, 0, 5};
        System.out.println("\n=== Move Zeros to End ===");
        System.out.println("Original: " + Arrays.toString(nums2));
        moveZerosToEnd(nums2);
        System.out.println("After moving zeros: " + Arrays.toString(nums2));

        // Merge Two Sorted Arrays
        int[] nums3 = {1, 3, 5, 7};
        int[] nums4 = {2, 4, 6, 8};
        System.out.println("\n=== Merge Two Sorted Arrays ===");
        System.out.println("Array 1: " + Arrays.toString(nums3));
        System.out.println("Array 2: " + Arrays.toString(nums4));
        int[] merged = mergeSortedArrays(nums3, nums4);
        System.out.println("Merged: " + Arrays.toString(merged));

        // Find Missing Number
        int[] nums5 = {3, 0, 1, 4, 2}; // Missing 5 (range 0-5)
        System.out.println("\n=== Find Missing Number ===");
        System.out.println("Array: " + Arrays.toString(nums5));
        System.out.println("Missing number: " + findMissingNumber(nums5));
    }

    // Remove Duplicates from Sorted Array
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int i = 0;
        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }
        return i + 1;
    }

    // Move Zeros to End
    public static void moveZerosToEnd(int[] nums) {
        int nonZeroIndex = 0;

        // Move all non-zero elements to front
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[nonZeroIndex++] = nums[i];
            }
        }

        // Fill remaining positions with zeros
        while (nonZeroIndex < nums.length) {
            nums[nonZeroIndex++] = 0;
        }
    }

    // Merge Two Sorted Arrays
    public static int[] mergeSortedArrays(int[] arr1, int[] arr2) {
        int[] result = new int[arr1.length + arr2.length];
        int i = 0, j = 0, k = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                result[k++] = arr1[i++];
            } else {
                result[k++] = arr2[j++];
            }
        }

        // Copy remaining elements
        while (i < arr1.length) {
            result[k++] = arr1[i++];
        }
        while (j < arr2.length) {
            result[k++] = arr2[j++];
        }

        return result;
    }

    // Find Missing Number (0 to n)
    public static int findMissingNumber(int[] nums) {
        int n = nums.length;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int num : nums) {
            actualSum += num;
        }

        return expectedSum - actualSum;
    }
}