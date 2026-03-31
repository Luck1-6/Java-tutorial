import java.util.*;

public class GreedyAlgorithms {
    public static void main(String[] args) {
        // Jump Game
        System.out.println("=== Jump Game ===");
        int[] jumps1 = {2, 3, 1, 1, 4};
        int[] jumps2 = {3, 2, 1, 0, 4};
        System.out.println("Can jump to end: " + canJump(jumps1));
        System.out.println("Can jump to end: " + canJump(jumps2));

        // Jump Game II (minimum jumps)
        System.out.println("\n=== Jump Game II ===");
        int[] jumps3 = {2, 3, 1, 1, 4};
        System.out.println("Minimum jumps needed: " + jump(jumps3));

        // Gas Station
        System.out.println("\n=== Gas Station ===");
        int[] gas = {1, 2, 3, 4, 5};
        int[] cost = {3, 4, 5, 1, 2};
        System.out.println("Starting station: " + canCompleteCircuit(gas, cost));

        // Candy Distribution
        System.out.println("\n=== Candy Distribution ===");
        int[] ratings = {1, 0, 2};
        System.out.println("Minimum candies needed: " + candy(ratings));

        // Task Scheduler
        System.out.println("\n=== Task Scheduler ===");
        char[] tasks = {'A', 'A', 'A', 'B', 'B', 'B'};
        int n = 2;
        System.out.println("Minimum time to complete tasks: " + leastInterval(tasks, n));

        // Lemonade Change
        System.out.println("\n=== Lemonade Change ===");
        int[] bills1 = {5, 5, 5, 10, 20};
        int[] bills2 = {5, 5, 10, 10, 20};
        System.out.println("Can provide change: " + lemonadeChange(bills1));
        System.out.println("Can provide change: " + lemonadeChange(bills2));

        // Queue Reconstruction by Height
        System.out.println("\n=== Queue Reconstruction by Height ===");
        int[][] people = {{7, 0}, {4, 4}, {7, 1}, {5, 0}, {6, 1}, {5, 2}};
        int[][] reconstructed = reconstructQueue(people);
        System.out.println("Reconstructed queue: " + Arrays.deepToString(reconstructed));

        // Minimum Number of Arrows to Burst Balloons
        System.out.println("\n=== Minimum Arrows to Burst Balloons ===");
        int[][] points = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        System.out.println("Minimum arrows needed: " + findMinArrowShots(points));

        // Non-overlapping Intervals
        System.out.println("\n=== Non-overlapping Intervals ===");
        int[][] intervals = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};
        System.out.println("Intervals to remove: " + eraseOverlapIntervals(intervals));
    }

    // Jump Game - Can reach the last index
    public static boolean canJump(int[] nums) {
        int farthest = 0;
        int currentEnd = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);

            if (i == currentEnd) {
                currentEnd = farthest;
            }

            if (currentEnd >= nums.length - 1) {
                return true;
            }
        }

        return currentEnd >= nums.length - 1;
    }

    // Jump Game II - Minimum jumps to reach end
    public static int jump(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);

            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;

                if (currentEnd >= nums.length - 1) {
                    break;
                }
            }
        }

        return jumps;
    }

    // Gas Station - Find starting point for circular route
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0;
        int totalCost = 0;
        int currentGas = 0;
        int start = 0;

        for (int i = 0; i < gas.length; i++) {
            totalGas += gas[i];
            totalCost += cost[i];
            currentGas += gas[i] - cost[i];

            if (currentGas < 0) {
                start = i + 1;
                currentGas = 0;
            }
        }

        return totalGas >= totalCost ? start : -1;
    }

    // Candy Distribution
    public static int candy(int[] ratings) {
        int n = ratings.length;
        int[] candies = new int[n];
        Arrays.fill(candies, 1);

        // Left to right pass
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }

        // Right to left pass
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }

        int total = 0;
        for (int candy : candies) {
            total += candy;
        }

        return total;
    }

    // Task Scheduler
    public static int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char task : tasks) {
            freq[task - 'A']++;
        }

        Arrays.sort(freq);
        int maxFreq = freq[25];
        int idleTime = (maxFreq - 1) * n;

        for (int i = 24; i >= 0; i--) {
            idleTime -= Math.min(maxFreq - 1, freq[i]);
        }

        return idleTime > 0 ? idleTime + tasks.length : tasks.length;
    }

    // Lemonade Change
    public static boolean lemonadeChange(int[] bills) {
        int five = 0;
        int ten = 0;

        for (int bill : bills) {
            if (bill == 5) {
                five++;
            } else if (bill == 10) {
                if (five == 0) return false;
                five--;
                ten++;
            } else { // bill == 20
                if (ten > 0 && five > 0) {
                    ten--;
                    five--;
                } else if (five >= 3) {
                    five -= 3;
                } else {
                    return false;
                }
            }
        }

        return true;
    }

    // Queue Reconstruction by Height
    public static int[][] reconstructQueue(int[][] people) {
        // Sort by height descending, then by k ascending
        Arrays.sort(people, (a, b) -> {
            if (a[0] != b[0]) return b[0] - a[0];
            return a[1] - b[1];
        });

        List<int[]> result = new ArrayList<>();

        for (int[] person : people) {
            result.add(person[1], person);
        }

        return result.toArray(new int[people.length][]);
    }

    // Minimum Number of Arrows to Burst Balloons
    public static int findMinArrowShots(int[][] points) {
        if (points.length == 0) return 0;

        // Sort by end point
        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));

        int arrows = 1;
        int currentEnd = points[0][1];

        for (int i = 1; i < points.length; i++) {
            if (points[i][0] > currentEnd) {
                arrows++;
                currentEnd = points[i][1];
            }
        }

        return arrows;
    }

    // Non-overlapping Intervals
    public static int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;

        // Sort by end time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int count = 0;
        int prevEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < prevEnd) {
                count++;
            } else {
                prevEnd = intervals[i][1];
            }
        }

        return count;
    }
}