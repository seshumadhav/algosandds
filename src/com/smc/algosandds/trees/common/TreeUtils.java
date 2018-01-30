package com.smc.algosandds.trees.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

import static com.smc.algosandds.trees.common.Node.NIL;

/**
 * @author seshu
 */
public class TreeUtils {

    public static Node convert(int[] array) {
        ArrayList<Node> nodes = new ArrayList<>();

        Map<Integer, Node> indexToNodesMap = new HashMap<>();
        for (int i = 0; i < array.length; i++) {
            int item = array[i];

            Node node;
            if (item == NIL) {
                node = Node.NULL;
            } else {
                node = new Node(item);
            }

            nodes.add(node);
            indexToNodesMap.put(i, node);
        }

        for (int i = 0; i < array.length; i++) {
            Node node = indexToNodesMap.get(i);

            if (node.isNull()) {
                continue;
            }

            int leftNodeIndex = 2*i + 1;
            int rightNodeIndex = 2*i + 2;

            node.left = leftNodeIndex < array.length ? indexToNodesMap.get(leftNodeIndex) : Node.NULL;
            node.right = rightNodeIndex < array.length ? indexToNodesMap.get(rightNodeIndex) : Node.NULL;
        }

        return indexToNodesMap.get(0);
    }

    public static void printTree(Node node) {
        Queue<Node> queue = new LinkedBlockingQueue<>();
        queue.add(node);

        while (!queue.isEmpty()) {
            Node thisNode = queue.poll();
            processNode(queue, thisNode);
        }
    }

    private static void processNode(Queue<Node> queue, Node node) {
        if (node.isNull()) {
            System.out.print(node.getPrintableData() + " ");
            return;
        }

        System.out.print(node.getPrintableData() + " ");
        if (node.isLeaf()) {
            return;
        }

        queue.add(node.left);
        queue.add(node.right);
    }

}
