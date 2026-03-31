import java.util.*;

public class ArrayIntermediateProblems {
    public static void main(String[] args) {
        // 3Sum Problem
        System.out.println("=== 3Sum Problem ===");
        int[] nums1 = {-1, 0, 1, 2, -1, -4};
        System.out.println("Array: " + Arrays.toString(nums1));
        List<List<Integer>> result3Sum = threeSum(nums1);
        System.out.println("3Sum results: " + result3Sum);

        // Container With Most Water
        System.out.println("\n=== Container With Most Water ===");
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("Heights: " + Arrays.toString(height));
        System.out.println("Max area: " + maxArea(height));

        // Trapping Rain Water
        System.out.println("\n=== Trapping Rain Water ===");
        int[] heights = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println("Heights: " + Arrays.toString(heights));
        System.out.println("Trapped water: " + trap(heights));

        // Next Permutation
        System.out.println("\n=== Next Permutation ===");
        int[] perm = {1, 2, 3};
        System.out.println("Original: " + Arrays.toString(perm));
        nextPermutation(perm);
        System.out.println("Next permutation: " + Arrays.toString(perm));

        // Rotate Array
        System.out.println("\n=== Rotate Array ===");
        int[] rotateArr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        System.out.println("Original: " + Arrays.toString(rotateArr));
        rotate(rotateArr, k);
        System.out.println("Rotated by " + k + ": " + Arrays.toString(rotateArr));
    }

    // 3Sum - Find all unique triplets that sum to zero
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue; // Skip duplicates

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // Skip duplicates
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return result;
    }

    // Container With Most Water - Two pointers
    public static int maxArea(int[] height) {
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;

        while (left < right) {
            int width = right - left;
            int currentHeight = Math.min(height[left], height[right]);
            int currentArea = width * currentHeight;
            maxArea = Math.max(maxArea, currentArea);

            // Move the pointer with smaller height
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }

    // Trapping Rain Water - Two pointers approach
    public static int trap(int[] height) {
        if (height.length == 0) return 0;

        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int trappedWater = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    trappedWater += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    trappedWater += rightMax - height[right];
                }
                right--;
            }
        }

        return trappedWater;
    }

    // Next Permutation
    public static void nextPermutation(int[] nums) {
        int i = nums.length - 2;

        // Find first decreasing element from right
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }

        if (i >= 0) {
            // Find smallest element larger than nums[i] from right
            int j = nums.length - 1;
            while (j >= 0 && nums[j] <= nums[i]) {
                j--;
            }
            // Swap
            swap(nums, i, j);
        }

        // Reverse the suffix
        reverse(nums, i + 1, nums.length - 1);
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }

    // Rotate Array - Using reversal algorithm
    public static void rotate(int[] nums, int k) {
        k %= nums.length;
        if (k < 0) {
            k += nums.length;
        }

        // Reverse entire array
        reverse(nums, 0, nums.length - 1);
        // Reverse first k elements
        reverse(nums, 0, k - 1);
        // Reverse remaining elements
        reverse(nums, k, nums.length - 1);
    }
}