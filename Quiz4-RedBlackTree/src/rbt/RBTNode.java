package rbt;

public class RBTNode<T extends Comparable<T>> {
    T data;
    RBTNode<T> left, right, parent;
    boolean isRed;

    public RBTNode(T data) {
        this.data = data;
        isRed = true;
        left = right = parent = null;
    }
}
