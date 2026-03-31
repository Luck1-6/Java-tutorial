import java.util.*;

public class TwoPointersSlidingWindow {
    public static void main(String[] args) {
        // Two Sum II - Sorted Array
        System.out.println("=== Two Sum II - Sorted Array ===");
        int[] numbers = {2, 7, 11, 15};
        int target = 9;
        int[] indices = twoSum(numbers, target);
        System.out.println("Indices: [" + indices[0] + ", " + indices[1] + "]");

        // Remove Duplicates from Sorted Array
        System.out.println("\n=== Remove Duplicates from Sorted Array ===");
        int[] duplicates = {1, 1, 2, 2, 3, 3, 3};
        int newLength = removeDuplicates(duplicates);
        System.out.println("New length: " + newLength);
        System.out.println("Array: " + Arrays.toString(Arrays.copyOf(duplicates, newLength)));

        // Move Zeroes
        System.out.println("\n=== Move Zeroes ===");
        int[] zeroes = {0, 1, 0, 3, 12};
        moveZeroes(zeroes);
        System.out.println("After moving zeroes: " + Arrays.toString(zeroes));

        // Longest Substring Without Repeating Characters
        System.out.println("\n=== Longest Substring Without Repeating Characters ===");
        String s1 = "abcabcbb";
        String s2 = "bbbbb";
        String s3 = "pwwkew";
        System.out.println("Length of '" + s1 + "': " + lengthOfLongestSubstring(s1));
        System.out.println("Length of '" + s2 + "': " + lengthOfLongestSubstring(s2));
        System.out.println("Length of '" + s3 + "': " + lengthOfLongestSubstring(s3));

        // Minimum Size Subarray Sum
        System.out.println("\n=== Minimum Size Subarray Sum ===");
        int[] subarray = {2, 3, 1, 2, 4, 3};
        int targetSum = 7;
        System.out.println("Minimum subarray length for sum " + targetSum + ": " +
                          minSubArrayLen(targetSum, subarray));

        // Sliding Window Maximum
        System.out.println("\n=== Sliding Window Maximum ===");
        int[] windowArr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        int[] maxWindow = maxSlidingWindow(windowArr, k);
        System.out.println("Sliding window maximums (k=" + k + "): " + Arrays.toString(maxWindow));

        // 3Sum Closest
        System.out.println("\n=== 3Sum Closest ===");
        int[] threeSumArr = {-1, 2, 1, -4};
        int threeSumTarget = 1;
        System.out.println("Closest 3Sum to " + threeSumTarget + ": " +
                          threeSumClosest(threeSumArr, threeSumTarget));

        // Trapping Rain Water
        System.out.println("\n=== Trapping Rain Water ===");
        int[] rain = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println("Trapped water: " + trap(rain));

        // Sort Colors (Dutch National Flag)
        System.out.println("\n=== Sort Colors ===");
        int[] colors = {2, 0, 2, 1, 1, 0};
        sortColors(colors);
        System.out.println("Sorted colors: " + Arrays.toString(colors));

        // Find All Anagrams in String
        System.out.println("\n=== Find All Anagrams in String ===");
        String s = "cbaebabacd";
        String p = "abc";
        List<Integer> anagramIndices = findAnagrams(s, p);
        System.out.println("Anagram indices of '" + p + "' in '" + s + "': " + anagramIndices);
    }

    // Two Sum II - Sorted Array
    public static int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1}; // 1-indexed
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[]{-1, -1};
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

    // Move Zeroes
    public static void moveZeroes(int[] nums) {
        int nonZeroIndex = 0;

        // Move all non-zero elements to the front
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[nonZeroIndex++] = nums[i];
            }
        }

        // Fill the rest with zeros
        while (nonZeroIndex < nums.length) {
            nums[nonZeroIndex++] = 0;
        }
    }

    // Longest Substring Without Repeating Characters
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

    // Minimum Size Subarray Sum
    public static int minSubArrayLen(int target, int[] nums) {
        int minLength = Integer.MAX_VALUE;
        int left = 0;
        int currentSum = 0;

        for (int right = 0; right < nums.length; right++) {
            currentSum += nums[right];

            while (currentSum >= target && left <= right) {
                minLength = Math.min(minLength, right - left + 1);
                currentSum -= nums[left];
                left++;
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    // Sliding Window Maximum
    public static int[] maxSlidingWindow(int[] nums, int k) {
        if (nums.length == 0) return new int[0];

        Deque<Integer> deque = new LinkedList<>();
        int[] result = new int[nums.length - k + 1];

        for (int i = 0; i < nums.length; i++) {
            // Remove elements outside the window
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }

            // Remove smaller elements from the back
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            // Add to result when window is complete
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }

        return result;
    }

    // 3Sum Closest
    public static int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closest = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (Math.abs(sum - target) < Math.abs(closest - target)) {
                    closest = sum;
                }

                if (sum < target) {
                    left++;
                } else if (sum > target) {
                    right--;
                } else {
                    return sum; // Exact match
                }
            }
        }

        return closest;
    }

    // Trapping Rain Water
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

    // Sort Colors (Dutch National Flag Problem)
    public static void sortColors(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, high);
                high--;
            }
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    // Find All Anagrams in String
    public static List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s.length() < p.length()) return result;

        int[] pCount = new int[26];
        int[] sCount = new int[26];

        // Initialize frequency counts
        for (char c : p.toCharArray()) {
            pCount[c - 'a']++;
        }

        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            sCount[s.charAt(right) - 'a']++;

            // Shrink window if it becomes larger than p
            if (right - left + 1 > p.length()) {
                sCount[s.charAt(left) - 'a']--;
                left++;
            }

            // Check if current window matches p
            if (right - left + 1 == p.length() && Arrays.equals(pCount, sCount)) {
                result.add(left);
            }
        }

        return result;
    }
}