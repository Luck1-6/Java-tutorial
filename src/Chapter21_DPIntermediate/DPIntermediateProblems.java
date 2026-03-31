import java.util.*;

public class DPIntermediateProblems {
    public static void main(String[] args) {
        // Unique Paths
        System.out.println("=== Unique Paths ===");
        System.out.println("Paths in 3x7 grid: " + uniquePaths(3, 7));
        System.out.println("Paths in 3x2 grid: " + uniquePaths(3, 2));

        // Unique Paths II (with obstacles)
        System.out.println("\n=== Unique Paths II ===");
        int[][] obstacleGrid = {
            {0, 0, 0},
            {0, 1, 0},
            {0, 0, 0}
        };
        System.out.println("Paths with obstacles: " + uniquePathsWithObstacles(obstacleGrid));

        // Minimum Path Sum
        System.out.println("\n=== Minimum Path Sum ===");
        int[][] grid = {
            {1, 3, 1},
            {1, 5, 1},
            {4, 2, 1}
        };
        System.out.println("Minimum path sum: " + minPathSum(grid));

        // Climbing Stairs (with variable steps)
        System.out.println("\n=== Climbing Stairs (Advanced) ===");
        System.out.println("Ways to climb 4 stairs (1 or 2 steps): " + climbStairs(4));
        System.out.println("Ways to climb 5 stairs (1, 2, or 3 steps): " + climbStairsVariable(5, new int[]{1, 2, 3}));

        // House Robber II (circular houses)
        System.out.println("\n=== House Robber II ===");
        int[] houses = {2, 3, 2};
        System.out.println("Max money (circular): " + rob(houses));

        int[] houses2 = {1, 2, 3, 1};
        System.out.println("Max money (circular): " + rob(houses2));

        // Longest Increasing Subsequence
        System.out.println("\n=== Longest Increasing Subsequence ===");
        int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("LIS length: " + lengthOfLIS(nums));

        // Edit Distance
        System.out.println("\n=== Edit Distance ===");
        String word1 = "horse";
        String word2 = "ros";
        System.out.println("Edit distance between '" + word1 + "' and '" + word2 + "': " + minDistance(word1, word2));

        // Partition Equal Subset Sum
        System.out.println("\n=== Partition Equal Subset Sum ===");
        int[] subsetNums = {1, 5, 11, 5};
        System.out.println("Array: " + Arrays.toString(subsetNums));
        System.out.println("Can partition into equal sum: " + canPartition(subsetNums));

        // Decode Ways
        System.out.println("\n=== Decode Ways ===");
        String s1 = "12";
        String s2 = "226";
        String s3 = "06";
        System.out.println("\"" + s1 + "\" has " + numDecodings(s1) + " ways");
        System.out.println("\"" + s2 + "\" has " + numDecodings(s2) + " ways");
        System.out.println("\"" + s3 + "\" has " + numDecodings(s3) + " ways");
    }

    // Unique Paths - DP Grid
    public static int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];

        // Initialize first row and column
        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }
        for (int j = 0; j < n; j++) {
            dp[0][j] = 1;
        }

        // Fill the dp table
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }

        return dp[m - 1][n - 1];
    }

    // Unique Paths II - With obstacles
    public static int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        if (obstacleGrid[0][0] == 1) return 0;

        int[][] dp = new int[m][n];
        dp[0][0] = 1;

        // Initialize first row
        for (int j = 1; j < n; j++) {
            if (obstacleGrid[0][j] == 0) {
                dp[0][j] = dp[0][j - 1];
            }
        }

        // Initialize first column
        for (int i = 1; i < m; i++) {
            if (obstacleGrid[i][0] == 0) {
                dp[i][0] = dp[i - 1][0];
            }
        }

        // Fill the dp table
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (obstacleGrid[i][j] == 0) {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }

        return dp[m - 1][n - 1];
    }

    // Minimum Path Sum
    public static int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        dp[0][0] = grid[0][0];

        // Initialize first row
        for (int j = 1; j < n; j++) {
            dp[0][j] = dp[0][j - 1] + grid[0][j];
        }

        // Initialize first column
        for (int i = 1; i < m; i++) {
            dp[i][0] = dp[i - 1][0] + grid[i][0];
        }

        // Fill the dp table
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = grid[i][j] + Math.min(dp[i - 1][j], dp[i][j - 1]);
            }
        }

        return dp[m - 1][n - 1];
    }

    // Climbing Stairs - Standard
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

    // Climbing Stairs with Variable Steps
    public static int climbStairsVariable(int n, int[] steps) {
        int[] dp = new int[n + 1];
        dp[0] = 1;

        for (int i = 1; i <= n; i++) {
            for (int step : steps) {
                if (i - step >= 0) {
                    dp[i] += dp[i - step];
                }
            }
        }

        return dp[n];
    }

    // House Robber II - Circular array
    public static int rob(int[] nums) {
        if (nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];
        if (nums.length == 2) return Math.max(nums[0], nums[1]);

        // Rob houses 0 to n-2 or 1 to n-1
        return Math.max(robHelper(nums, 0, nums.length - 2),
                       robHelper(nums, 1, nums.length - 1));
    }

    private static int robHelper(int[] nums, int start, int end) {
        int prev2 = 0;
        int prev1 = 0;

        for (int i = start; i <= end; i++) {
            int current = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    // Longest Increasing Subsequence
    public static int lengthOfLIS(int[] nums) {
        if (nums.length == 0) return 0;

        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1);

        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }

        int maxLength = 0;
        for (int length : dp) {
            maxLength = Math.max(maxLength, length);
        }

        return maxLength;
    }

    // Edit Distance (Levenshtein Distance)
    public static int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        int[][] dp = new int[m + 1][n + 1];

        // Initialize base cases
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        // Fill the dp table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(Math.min(dp[i - 1][j], dp[i][j - 1]), dp[i - 1][j - 1]);
                }
            }
        }

        return dp[m][n];
    }

    // Partition Equal Subset Sum
    public static boolean canPartition(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        if (totalSum % 2 != 0) return false;

        int target = totalSum / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        for (int num : nums) {
            for (int j = target; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num];
            }
        }

        return dp[target];
    }

    // Decode Ways
    public static int numDecodings(String s) {
        if (s == null || s.length() == 0 || s.charAt(0) == '0') return 0;

        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            // Single digit
            int single = Integer.valueOf(s.substring(i - 1, i));
            if (single >= 1 && single <= 9) {
                dp[i] += dp[i - 1];
            }

            // Two digits
            int twoDigits = Integer.valueOf(s.substring(i - 2, i));
            if (twoDigits >= 10 && twoDigits <= 26) {
                dp[i] += dp[i - 2];
            }
        }

        return dp[n];
    }
}