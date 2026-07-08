package bst;

public class BSTNode<T extends Comparable<T>> {
    T data;
    BSTNode<T> left, right, parent;

    public BSTNode(T data) {
        this.data = data;
        left = right = parent = null;
    }
}
