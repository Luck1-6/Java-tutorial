public class TwoSumProblem {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        System.out.println("Array: " + java.util.Arrays.toString(nums));
        System.out.println("Target: " + target);

        // Method 1: Brute Force - O(n^2)
        int[] result1 = twoSumBruteForce(nums, target);
        System.out.println("Brute Force Result: [" + result1[0] + ", " + result1[1] + "]");

        // Method 2: HashMap - O(n)
        int[] result2 = twoSumHashMap(nums, target);
        System.out.println("HashMap Result: [" + result2[0] + ", " + result2[1] + "]");
    }

    // Brute Force Approach
    public static int[] twoSumBruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1}; // No solution found
    }

    // HashMap Approach
    public static int[] twoSumHashMap(int[] nums, int target) {
        java.util.HashMap<Integer, Integer> map = new java.util.HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{-1, -1}; // No solution found
    }
}