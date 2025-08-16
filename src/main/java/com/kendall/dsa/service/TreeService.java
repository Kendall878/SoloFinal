package com.kendall.dsa.service;

import com.kendall.dsa.model.TreeNode;
import org.springframework.stereotype.Service;

@Service
public class TreeService {

    public TreeNode buildBst(int[] values) {
        BinarySearchTree bst = new BinarySearchTree();
        for (int v : values) bst.insert(v);
        return bst.getRoot();
    }

    public TreeNode buildBalancedBst(int[] values) {
        return BinarySearchTree.buildBalanced(values);
    }
}
