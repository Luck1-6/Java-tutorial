import java.util.*;

// TreeNode class
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

public class TreeIntermediateProblems {
    public static void main(String[] args) {
        // Create a sample binary tree
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        // Level Order Traversal
        System.out.println("=== Level Order Traversal ===");
        List<List<Integer>> levels = levelOrder(root);
        System.out.println("Level order: " + levels);

        // Validate Binary Search Tree
        System.out.println("\n=== Validate Binary Search Tree ===");
        TreeNode bst = new TreeNode(2);
        bst.left = new TreeNode(1);
        bst.right = new TreeNode(3);
        System.out.println("Is BST: " + isValidBST(bst));

        TreeNode notBst = new TreeNode(5);
        notBst.left = new TreeNode(1);
        notBst.right = new TreeNode(4);
        notBst.right.left = new TreeNode(3);
        notBst.right.right = new TreeNode(6);
        System.out.println("Is BST: " + isValidBST(notBst));

        // Lowest Common Ancestor
        System.out.println("\n=== Lowest Common Ancestor ===");
        TreeNode lcaRoot = new TreeNode(3);
        lcaRoot.left = new TreeNode(5);
        lcaRoot.right = new TreeNode(1);
        lcaRoot.left.left = new TreeNode(6);
        lcaRoot.left.right = new TreeNode(2);
        lcaRoot.right.left = new TreeNode(0);
        lcaRoot.right.right = new TreeNode(8);
        lcaRoot.left.right.left = new TreeNode(7);
        lcaRoot.left.right.right = new TreeNode(4);

        TreeNode p = lcaRoot.left; // 5
        TreeNode q = lcaRoot.left.right.right; // 4
        TreeNode lca = lowestCommonAncestor(lcaRoot, p, q);
        System.out.println("LCA of " + p.val + " and " + q.val + " is: " + lca.val);

        // Binary Tree Right Side View
        System.out.println("\n=== Binary Tree Right Side View ===");
        List<Integer> rightView = rightSideView(root);
        System.out.println("Right side view: " + rightView);

        // Sum Root to Leaf Numbers
        System.out.println("\n=== Sum Root to Leaf Numbers ===");
        TreeNode sumTree = new TreeNode(1);
        sumTree.left = new TreeNode(2);
        sumTree.right = new TreeNode(3);
        System.out.println("Sum of root to leaf numbers: " + sumNumbers(sumTree));
    }

    // Level Order Traversal (BFS)
    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();

        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }

            result.add(currentLevel);
        }

        return result;
    }

    // Validate Binary Search Tree
    public static boolean isValidBST(TreeNode root) {
        return isValidBSTHelper(root, null, null);
    }

    private static boolean isValidBSTHelper(TreeNode node, Integer min, Integer max) {
        if (node == null) return true;

        if ((min != null && node.val <= min) || (max != null && node.val >= max)) {
            return false;
        }

        return isValidBSTHelper(node.left, min, node.val) &&
               isValidBSTHelper(node.right, node.val, max);
    }

    // Lowest Common Ancestor
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) return root;
        return left != null ? left : right;
    }

    // Binary Tree Right Side View
    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();

        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();

                // Add the last node of each level (rightmost)
                if (i == levelSize - 1) {
                    result.add(node.val);
                }

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }

        return result;
    }

    // Sum Root to Leaf Numbers
    public static int sumNumbers(TreeNode root) {
        return sumNumbersHelper(root, 0);
    }

    private static int sumNumbersHelper(TreeNode node, int currentSum) {
        if (node == null) return 0;

        currentSum = currentSum * 10 + node.val;

        if (node.left == null && node.right == null) {
            return currentSum;
        }

        return sumNumbersHelper(node.left, currentSum) +
               sumNumbersHelper(node.right, currentSum);
    }
}