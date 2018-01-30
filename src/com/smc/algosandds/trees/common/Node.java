package com.smc.algosandds.trees.common;

/**
 * @author seshu
 */
public class Node {

    public static int NIL = Integer.MIN_VALUE;

    int data;
    Node left = Node.NULL;
    Node right = Node.NULL;

    public Node(int data) {
        this.data = data;
    }

    public Node(int data, Node left, Node right) {
        this.data = data;
        this.left = left;
        this.right = right;
    }

    public int getData() {
        return data;
    }

    public void setData(int data) {
        this.data = data;
    }

    public Node getLeft() {
        return left;
    }

    public void setLeft(Node left) {
        this.left = left;
    }

    public Node getRight() {
        return right;
    }

    public void setRight(Node right) {
        this.right = right;
    }

    public static Node NULL = new Node(NIL);

    public boolean isNull() {
        return getData() == NIL;
    }

    public boolean isLeaf() {
        return getLeft() == NULL && getRight() == NULL;
    }

    public String getPrintableData() {
        return isNull() ? "NIL" : "" + this.getData();
    }

    @Override
    public String toString() {
        return "[" + getPrintableData()  + "]";
    }
}
