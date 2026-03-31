public class DynamicProgrammingProblems {
    public static void main(String[] args) {
        // Climbing Stairs
        System.out.println("=== Climbing Stairs ===");
        System.out.println("Ways to climb 2 stairs: " + climbStairs(2));
        System.out.println("Ways to climb 3 stairs: " + climbStairs(3));
        System.out.println("Ways to climb 5 stairs: " + climbStairs(5));

        // Fibonacci
        System.out.println("\n=== Fibonacci ===");
        System.out.println("Fibonacci(10): " + fibonacci(10));
        System.out.println("Fibonacci(20): " + fibonacci(20));

        // Maximum Subarray (Kadane's Algorithm)
        System.out.println("\n=== Maximum Subarray ===");
        int[] nums1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Array: " + java.util.Arrays.toString(nums1));
        System.out.println("Max subarray sum: " + maxSubarray(nums1));

        int[] nums2 = {1};
        System.out.println("Array: " + java.util.Arrays.toString(nums2));
        System.out.println("Max subarray sum: " + maxSubarray(nums2));

        int[] nums3 = {5, 4, -1, 7, 8};
        System.out.println("Array: " + java.util.Arrays.toString(nums3));
        System.out.println("Max subarray sum: " + maxSubarray(nums3));

        // House Robber
        System.out.println("\n=== House Robber ===");
        int[] houses1 = {1, 2, 3, 1};
        System.out.println("Houses: " + java.util.Arrays.toString(houses1));
        System.out.println("Max money: " + rob(houses1));

        int[] houses2 = {2, 7, 9, 3, 1};
        System.out.println("Houses: " + java.util.Arrays.toString(houses2));
        System.out.println("Max money: " + rob(houses2));

        // Coin Change
        System.out.println("\n=== Coin Change ===");
        int[] coins = {1, 2, 5};
        System.out.println("Coins: " + java.util.Arrays.toString(coins));
        System.out.println("Min coins for 11: " + coinChange(coins, 11));
        System.out.println("Min coins for 3: " + coinChange(coins, 3));
    }

    // Climbing Stairs
    public static int climbStairs(int n) {
        if (n <= 2) return n;

        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;

        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    // Fibonacci
    public static int fibonacci(int n) {
        if (n <= 1) return n;

        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    // Maximum Subarray (Kadane's Algorithm)
    public static int maxSubarray(int[] nums) {
        int maxSoFar = nums[0];
        int maxEndingHere = nums[0];

        for (int i = 1; i < nums.length; i++) {
            maxEndingHere = Math.max(nums[i], maxEndingHere + nums[i]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }

        return maxSoFar;
    }

    // House Robber
    public static int rob(int[] nums) {
        if (nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];

        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }

        return dp[nums.length - 1];
    }

    // Coin Change
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        java.util.Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }
}