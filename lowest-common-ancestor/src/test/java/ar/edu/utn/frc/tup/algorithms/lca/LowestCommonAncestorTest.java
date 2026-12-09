package ar.edu.utn.frc.tup.algorithms.lca;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LowestCommonAncestorTest {

    private TreeNode buildSampleBst() {
        TreeNode root = new TreeNode(6);
        TreeNode n2 = new TreeNode(2);
        TreeNode n8 = new TreeNode(8);
        TreeNode n0 = new TreeNode(0);
        TreeNode n4 = new TreeNode(4);
        TreeNode n7 = new TreeNode(7);
        TreeNode n9 = new TreeNode(9);
        root.setLeft(n2);
        root.setRight(n8);
        n2.setLeft(n0);
        n2.setRight(n4);
        n8.setLeft(n7);
        n8.setRight(n9);
        return root;
    }

    @Test
    void findsLcaAcrossRoot() {
        LowestCommonAncestor lca = new LowestCommonAncestor();
        assertEquals(6, lca.find(buildSampleBst(), 2, 8).getValue());
        assertEquals(6, lca.find(buildSampleBst(), 8, 2).getValue());
    }

    @Test
    void findsLcaInLeftSubtree() {
        LowestCommonAncestor lca = new LowestCommonAncestor();
        assertEquals(2, lca.find(buildSampleBst(), 0, 4).getValue());
    }

    @Test
    void findsLcaInRightSubtree() {
        LowestCommonAncestor lca = new LowestCommonAncestor();
        assertEquals(8, lca.find(buildSampleBst(), 7, 9).getValue());
    }

    @Test
    void returnsAncestorWhenOneNodeIsAncestorOfOther() {
        LowestCommonAncestor lca = new LowestCommonAncestor();
        assertEquals(2, lca.find(buildSampleBst(), 2, 4).getValue());
    }

    @Test
    void throwsOnNullRoot() {
        LowestCommonAncestor lca = new LowestCommonAncestor();
        assertThrows(IllegalArgumentException.class, () -> lca.find(null, 1, 2));
    }

    @Test
    void throwsWhenValuesNotInTree() {
        LowestCommonAncestor lca = new LowestCommonAncestor();
        assertThrows(IllegalArgumentException.class, () -> lca.find(buildSampleBst(), 100, 200));
    }
}
