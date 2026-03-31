import java.util.*;

public class BacktrackingProblems {
    public static void main(String[] args) {
        // Subsets
        System.out.println("=== Subsets ===");
        int[] nums1 = {1, 2, 3};
        List<List<Integer>> subsets = subsets(nums1);
        System.out.println("All subsets: " + subsets);

        // Subsets II (with duplicates)
        System.out.println("\n=== Subsets II ===");
        int[] nums2 = {1, 2, 2};
        List<List<Integer>> subsetsII = subsetsWithDup(nums2);
        System.out.println("Subsets with duplicates: " + subsetsII);

        // Permutations
        System.out.println("\n=== Permutations ===");
        int[] nums3 = {1, 2, 3};
        List<List<Integer>> permutations = permute(nums3);
        System.out.println("All permutations: " + permutations);

        // Permutations II (with duplicates)
        System.out.println("\n=== Permutations II ===");
        int[] nums4 = {1, 1, 2};
        List<List<Integer>> permutationsII = permuteUnique(nums4);
        System.out.println("Unique permutations: " + permutationsII);

        // Combination Sum
        System.out.println("\n=== Combination Sum ===");
        int[] candidates = {2, 3, 6, 7};
        int target = 7;
        List<List<Integer>> combinations = combinationSum(candidates, target);
        System.out.println("Combinations that sum to " + target + ": " + combinations);

        // Combination Sum II
        System.out.println("\n=== Combination Sum II ===");
        int[] candidates2 = {10, 1, 2, 7, 6, 1, 5};
        int target2 = 8;
        List<List<Integer>> combinations2 = combinationSum2(candidates2, target2);
        System.out.println("Unique combinations that sum to " + target2 + ": " + combinations2);

        // N-Queens
        System.out.println("\n=== N-Queens ===");
        int n = 4;
        List<List<String>> solutions = solveNQueens(n);
        System.out.println("Solutions for " + n + "-Queens:");
        for (List<String> solution : solutions) {
            for (String row : solution) {
                System.out.println(row);
            }
            System.out.println();
        }

        // Word Search
        System.out.println("\n=== Word Search ===");
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        String word1 = "ABCCED";
        String word2 = "SEE";
        String word3 = "ABCB";
        System.out.println("Word '" + word1 + "' exists: " + exist(board, word1));
        System.out.println("Word '" + word2 + "' exists: " + exist(board, word2));
        System.out.println("Word '" + word3 + "' exists: " + exist(board, word3));

        // Generate Parentheses
        System.out.println("\n=== Generate Parentheses ===");
        int nParens = 3;
        List<String> parentheses = generateParenthesis(nParens);
        System.out.println("Valid parentheses combinations for n=" + nParens + ": " + parentheses);
    }

    // Subsets - Backtracking
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrackSubsets(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrackSubsets(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            backtrackSubsets(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }

    // Subsets II - With duplicates
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        backtrackSubsetsWithDup(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrackSubsetsWithDup(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) continue; // Skip duplicates

            current.add(nums[i]);
            backtrackSubsetsWithDup(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }

    // Permutations
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrackPermute(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private static void backtrackPermute(int[] nums, boolean[] used, List<Integer> current, List<List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;

            used[i] = true;
            current.add(nums[i]);
            backtrackPermute(nums, used, current, result);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    // Permutations II - With duplicates
    public static List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        backtrackPermuteUnique(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private static void backtrackPermuteUnique(int[] nums, boolean[] used, List<Integer> current, List<List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i] || (i > 0 && nums[i] == nums[i - 1] && !used[i - 1])) continue;

            used[i] = true;
            current.add(nums[i]);
            backtrackPermuteUnique(nums, used, current, result);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    // Combination Sum
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrackCombinationSum(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrackCombinationSum(int[] candidates, int target, int start, List<Integer> current, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > target) break;

            current.add(candidates[i]);
            backtrackCombinationSum(candidates, target - candidates[i], i, current, result);
            current.remove(current.size() - 1);
        }
    }

    // Combination Sum II
    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrackCombinationSum2(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrackCombinationSum2(int[] candidates, int target, int start, List<Integer> current, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (i > start && candidates[i] == candidates[i - 1]) continue; // Skip duplicates
            if (candidates[i] > target) break;

            current.add(candidates[i]);
            backtrackCombinationSum2(candidates, target - candidates[i], i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }

    // N-Queens
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        backtrackNQueens(board, 0, result);
        return result;
    }

    private static void backtrackNQueens(char[][] board, int row, List<List<String>> result) {
        if (row == board.length) {
            result.add(constructBoard(board));
            return;
        }

        for (int col = 0; col < board.length; col++) {
            if (isValidQueen(board, row, col)) {
                board[row][col] = 'Q';
                backtrackNQueens(board, row + 1, result);
                board[row][col] = '.';
            }
        }
    }

    private static boolean isValidQueen(char[][] board, int row, int col) {
        // Check column
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
        }

        // Check diagonal (top-left)
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }

        // Check diagonal (top-right)
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') return false;
        }

        return true;
    }

    private static List<String> constructBoard(char[][] board) {
        List<String> result = new ArrayList<>();
        for (char[] row : board) {
            result.add(new String(row));
        }
        return result;
    }

    // Word Search
    public static boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == word.charAt(0) && backtrackWordSearch(board, word, i, j, 0)) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean backtrackWordSearch(char[][] board, String word, int i, int j, int index) {
        if (index == word.length()) return true;

        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length ||
            board[i][j] != word.charAt(index)) {
            return false;
        }

        char temp = board[i][j];
        board[i][j] = '#'; // Mark as visited

        boolean found = backtrackWordSearch(board, word, i + 1, j, index + 1) ||
                        backtrackWordSearch(board, word, i - 1, j, index + 1) ||
                        backtrackWordSearch(board, word, i, j + 1, index + 1) ||
                        backtrackWordSearch(board, word, i, j - 1, index + 1);

        board[i][j] = temp; // Restore
        return found;
    }

    // Generate Parentheses
    public static List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrackParentheses(result, "", 0, 0, n);
        return result;
    }

    private static void backtrackParentheses(List<String> result, String current, int open, int close, int max) {
        if (current.length() == max * 2) {
            result.add(current);
            return;
        }

        if (open < max) {
            backtrackParentheses(result, current + "(", open + 1, close, max);
        }

        if (close < open) {
            backtrackParentheses(result, current + ")", open, close + 1, max);
        }
    }
}