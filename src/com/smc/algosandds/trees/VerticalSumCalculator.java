package com.smc.algosandds.trees;

import java.util.HashMap;
import java.util.Map;

/**
 * @author seshu
 */
public class VerticalSumCalculator {

    private Map<Integer, Integer> map = new HashMap<>();

    public static void main(String[] args) {
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);
        Node four = new Node(4);
        Node five = new Node(5);
        Node six = new Node(6);
        Node seven = new Node(7);

        Node root = one;
        one.left(two).right(three);
        two.left(four).right(five);
        three.left(six).right(seven);

        VerticalSumCalculator vsc = new VerticalSumCalculator();
        vsc.run(root);
    }

    private void run(Node root) {
        computeHorizontalDistance(root, 0);

        System.out.println("Vertical Sums: \n");
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    private void computeHorizontalDistance(Node root, int distanceTravelledSoFar) {
        // System.out.println("computeHorizontalDistance(" + root.data + ", " + distanceTravelledSoFar + ")");
        if (root.isNil()) {
            return;
        }

        put(distanceTravelledSoFar, root.data);
        // System.out.println("Horizontal Distance of '" + root.data + "': " + distanceTravelledSoFar);

        if (!root.left.isNil()) {
            computeHorizontalDistance(root.left, distanceTravelledSoFar - 1);
        }

        if (!root.right.isNil()) {
            computeHorizontalDistance(root.right, distanceTravelledSoFar + 1);
        }
    }

    private void put(int key, int value) {
        insertIfNotPresent(key);
        map.put(key, map.get(key) + value);
    }

    private int get(int key) {
        insertIfNotPresent(key);
        return map.get(key);
    }

    private void insertIfNotPresent(int key) {
        if (!map.containsKey(key)) {
            map.put(key, 0);
        }
    }
}

class Node {
    int data;
    Node left = NIL;
    Node right = NIL;

    public Node(int data) {
        this.data = data;
    }

    public Node data(int data) {
        this.data = data;
        return this;
    }

    public Node left(Node left) {
        this.left = left;
        return this;
    }

    public Node right(Node right) {
        this.right = right;
        return this;
    }

    public static final Node NIL = (new Node(-1)).left(null).right(null);

    public boolean isNil() {
        return this == NIL;
    }

}
