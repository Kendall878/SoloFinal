package com.kendall.dsa.service;

import com.kendall.dsa.model.TreeNode;
import java.util.*;

public class BinarySearchTree {
    private TreeNode root;

    public void insert(int value) {
        root = insertRec(root, value);
    }

    private TreeNode insertRec(TreeNode node, int value) {
        if (node == null) return new TreeNode(value);
        if (value < node.value) node.left = insertRec(node.left, value);
        else if (value > node.value) node.right = insertRec(node.right, value);
        // duplicates ignored
        return node;
    }

    public TreeNode getRoot() { return root; }

    public static TreeNode buildBalanced(int[] values) {
        int[] uniqueSorted = Arrays.stream(values).distinct().sorted().toArray();
        return buildBalancedFromSorted(uniqueSorted, 0, uniqueSorted.length - 1);
    }

    private static TreeNode buildBalancedFromSorted(int[] arr, int lo, int hi) {
        if (lo > hi) return null;
        int mid = (lo + hi) >>> 1;
        TreeNode node = new TreeNode(arr[mid]);
        node.left = buildBalancedFromSorted(arr, lo, mid - 1);
        node.right = buildBalancedFromSorted(arr, mid + 1, hi);
        return node;
    }

    public static Map<String, Object> toMap(TreeNode node) {
        if (node == null) return null;
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("value", node.value);
        m.put("left", toMap(node.left));
        m.put("right", toMap(node.right));
        return m;
    }

    public static int height(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    public static List<Integer> inorder(TreeNode node) {
        List<Integer> res = new ArrayList<>();
        inorderRec(node, res);
        return res;
    }
    private static void inorderRec(TreeNode node, List<Integer> res) {
        if (node == null) return;
        inorderRec(node.left, res);
        res.add(node.value);
        inorderRec(node.right, res);
    }
}
