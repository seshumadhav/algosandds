package com.smc.algosandds.trees;

import apple.laf.JRSUIUtils;
import com.smc.algosandds.trees.common.Node;
import com.smc.algosandds.trees.common.TreeUtils;

import static com.smc.algosandds.trees.common.Node.NIL;

/**
 * @author seshu
 */
public class HeightOfBinaryTree {

    public static final void main(String[] args) {
//        Node root = TreeUtils.convert(new int[]{4, 8, 3, 2, NIL, 9, NIL});
        Node root = TreeUtils.convert(new int[]{4,
                8, 3,
                2, NIL, 9, NIL,
                NIL, NIL, NIL, NIL, NIL, 15, NIL, NIL});
        TreeUtils.printTree(root);
        System.out.println("\nHeight: " + getHeight(root));
    }

    static int getHeight(Node node) {
        if (node.isNull()) {
            return 0;
        }

        return 1 + Math.max(getHeight(node.getLeft()), getHeight(node.getRight()));
    }

}
