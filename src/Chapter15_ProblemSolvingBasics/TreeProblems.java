import java.util.Queue;
import java.util.LinkedList;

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

public class TreeProblems {
    public static void main(String[] args) {
        // Create a binary tree:
        //       3
        //      / \
        //     9  20
        //       /  \
        //      15   7
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        System.out.println("=== Binary Tree Traversals ===");
        System.out.print("Inorder: ");
        inorderTraversal(root);
        System.out.println();

        System.out.print("Preorder: ");
        preorderTraversal(root);
        System.out.println();

        System.out.print("Postorder: ");
        postorderTraversal(root);
        System.out.println();

        System.out.print("Level Order: ");
        levelOrderTraversal(root);
        System.out.println();

        // Maximum Depth
        System.out.println("\n=== Maximum Depth ===");
        System.out.println("Max depth: " + maxDepth(root));

        // Symmetric Tree
        System.out.println("\n=== Symmetric Tree ===");
        TreeNode symmetricTree = new TreeNode(1);
        symmetricTree.left = new TreeNode(2);
        symmetricTree.right = new TreeNode(2);
        symmetricTree.left.left = new TreeNode(3);
        symmetricTree.left.right = new TreeNode(4);
        symmetricTree.right.left = new TreeNode(4);
        symmetricTree.right.right = new TreeNode(3);

        System.out.println("Is symmetric: " + isSymmetric(symmetricTree));

        // Path Sum
        System.out.println("\n=== Path Sum ===");
        System.out.println("Has path sum 22: " + hasPathSum(root, 22));
        System.out.println("Has path sum 5: " + hasPathSum(root, 5));
    }

    // Inorder Traversal
    public static void inorderTraversal(TreeNode root) {
        if (root == null) return;

        inorderTraversal(root.left);
        System.out.print(root.val + " ");
        inorderTraversal(root.right);
    }

    // Preorder Traversal
    public static void preorderTraversal(TreeNode root) {
        if (root == null) return;

        System.out.print(root.val + " ");
        preorderTraversal(root.left);
        preorderTraversal(root.right);
    }

    // Postorder Traversal
    public static void postorderTraversal(TreeNode root) {
        if (root == null) return;

        postorderTraversal(root.left);
        postorderTraversal(root.right);
        System.out.print(root.val + " ");
    }

    // Level Order Traversal
    public static void levelOrderTraversal(TreeNode root) {
        if (root == null) return;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            System.out.print(node.val + " ");

            if (node.left != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);
        }
    }

    // Maximum Depth
    public static int maxDepth(TreeNode root) {
        if (root == null) return 0;

        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        return Math.max(leftDepth, rightDepth) + 1;
    }

    // Symmetric Tree
    public static boolean isSymmetric(TreeNode root) {
        if (root == null) return true;

        return isMirror(root.left, root.right);
    }

    private static boolean isMirror(TreeNode left, TreeNode right) {
        if (left == null && right == null) return true;
        if (left == null || right == null) return false;

        return (left.val == right.val) &&
               isMirror(left.left, right.right) &&
               isMirror(left.right, right.left);
    }

    // Path Sum
    public static boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) return false;

        // If it's a leaf node
        if (root.left == null && root.right == null) {
            return root.val == targetSum;
        }

        // Recursively check left and right subtrees
        return hasPathSum(root.left, targetSum - root.val) ||
               hasPathSum(root.right, targetSum - root.val);
    }
}