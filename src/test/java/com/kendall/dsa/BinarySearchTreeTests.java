package com.kendall.dsa;

import com.kendall.dsa.model.TreeNode;
import com.kendall.dsa.service.BinarySearchTree;
import com.kendall.dsa.service.TreeService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class BinarySearchTreeTests {

    @Test
    void inorderTraversalIsSorted() {
        int[] values = new int[] {8,3,10,1,6,14,4,7,13};
        TreeService svc = new TreeService();
        TreeNode root = svc.buildBst(values);
        List<Integer> inorder = BinarySearchTree.inorder(root);
        List<Integer> sortedUnique = Arrays.stream(values).distinct().sorted().boxed().toList();
        assertEquals(sortedUnique, inorder);
    }

    @Test
    void balancedHeightIsLogNish() {
        int n = 100;
        int[] values = java.util.stream.IntStream.rangeClosed(1, n).toArray();
        TreeNode root = new TreeService().buildBalancedBst(values);
        int h = BinarySearchTree.height(root);
        int maxReasonable = (int)(Math.floor(Math.log(n)/Math.log(2)) + 2);
        assertTrue(h <= maxReasonable);
    }

    @Test
    void toMapContainsValueAndChildren() {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(7);
        var map = BinarySearchTree.toMap(root);
        assertEquals(5, map.get("value"));
        assertNotNull(map.get("left"));
        assertNotNull(map.get("right"));
    }
}
