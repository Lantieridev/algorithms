package ar.edu.utn.frc.tup.algorithms.lca;

/**
 * Finds the Lowest Common Ancestor (LCA) of two values in a Binary Search Tree.
 * Time complexity: O(h) where h is the height of the tree.
 * Space complexity: O(1) iterative.
 */
public class LowestCommonAncestor {

    /**
     * Returns the lowest common ancestor node of {@code p} and {@code q} in the BST
     * rooted at {@code root}.
     *
     * @throws IllegalArgumentException if {@code root} is null
     */
    public TreeNode find(TreeNode root, int p, int q) {
        if (root == null) {
            throw new IllegalArgumentException("Root node must not be null");
        }
        TreeNode current = root;
        while (current != null) {
            if (p < current.getValue() && q < current.getValue()) {
                current = current.getLeft();
            } else if (p > current.getValue() && q > current.getValue()) {
                current = current.getRight();
            } else {
                return current;
            }
        }
        throw new IllegalArgumentException("Values not found in BST: " + p + ", " + q);
    }
}
