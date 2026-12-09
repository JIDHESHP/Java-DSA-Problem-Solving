import java.util.*;

/** Binary tree problems. */
public class Trees {
    public static class Node {
        public int val; public Node left, right;
        public Node(int val) { this.val = val; }
    }

    // 1. Level order traversal — O(n)
    public static List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> out = new ArrayList<>();
        if (root == null) return out;
        Queue<Node> q = new ArrayDeque<>(); q.offer(root);
        while (!q.isEmpty()) {
            int size = q.size(); List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                Node x = q.poll(); level.add(x.val);
                if (x.left != null) q.offer(x.left);
                if (x.right != null) q.offer(x.right);
            }
            out.add(level);
        }
        return out;
    }

    // 2. Diameter of binary tree — O(n)
    private static int diameter;
    public static int diameterOfBinaryTree(Node root) {
        diameter = 0; height(root); return diameter;
    }
    private static int height(Node n) {
        if (n == null) return 0;
        int l = height(n.left), r = height(n.right);
        diameter = Math.max(diameter, l + r);
        return 1 + Math.max(l, r);
    }

    // 3. Validate binary search tree — O(n)
    public static boolean isValidBST(Node root) {
        return valid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    private static boolean valid(Node n, long low, long high) {
        if (n == null) return true;
        if (n.val <= low || n.val >= high) return false;
        return valid(n.left, low, n.val) && valid(n.right, n.val, high);
    }

    // 4. Lowest common ancestor in a binary tree — O(n)
    public static Node lowestCommonAncestor(Node root, Node p, Node q) {
        if (root == null || root == p || root == q) return root;
        Node left = lowestCommonAncestor(root.left, p, q);
        Node right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) return root;
        return left != null ? left : right;
    }
}
