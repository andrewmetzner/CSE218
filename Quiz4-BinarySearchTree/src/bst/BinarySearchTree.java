package bst;

public class BinarySearchTree<T extends Comparable<T>> {

    private BSTNode<T> root;

    public BinarySearchTree() {
        root = null;
    }

    // ------------------------------------------------------------------ insert
    public void insert(T data) {
        BSTNode<T> node = new BSTNode<>(data);
        if (root == null) {
            root = node;
            return;
        }
        BSTNode<T> curr = root, parent = null;
        while (curr != null) {
            parent = curr;
            int cmp = data.compareTo(curr.data);
            if (cmp < 0)      curr = curr.left;
            else if (cmp > 0) curr = curr.right;
            else return; // duplicate — ignore
        }
        node.parent = parent;
        if (data.compareTo(parent.data) < 0) parent.left  = node;
        else                                  parent.right = node;
    }

    // ------------------------------------------------------------------ search
    public boolean search(T data) {
        return findNode(data) != null;
    }

    private BSTNode<T> findNode(T data) {
        BSTNode<T> curr = root;
        while (curr != null) {
            int cmp = data.compareTo(curr.data);
            if      (cmp < 0) curr = curr.left;
            else if (cmp > 0) curr = curr.right;
            else              return curr;
        }
        return null;
    }

    // ------------------------------------------------------------------ delete
    public void delete(T data) {
        BSTNode<T> node = findNode(data);
        if (node == null) return;

        if (node.left != null && node.right != null) {
            // Replace value with in-order successor, then delete successor
            BSTNode<T> successor = minimum(node.right);
            node.data = successor.data;
            node = successor;
        }
        // node now has at most one child
        BSTNode<T> child = (node.left != null) ? node.left : node.right;
        transplant(node, child);
    }

    private void transplant(BSTNode<T> u, BSTNode<T> v) {
        if (u.parent == null)            root = v;
        else if (u == u.parent.left)     u.parent.left  = v;
        else                             u.parent.right = v;
        if (v != null) v.parent = u.parent;
    }

    // --------------------------------------------------------------- min / max
    public T minimum() {
        if (root == null) throw new RuntimeException("Tree is empty");
        return minimum(root).data;
    }

    private BSTNode<T> minimum(BSTNode<T> node) {
        while (node.left != null) node = node.left;
        return node;
    }

    public T maximum() {
        if (root == null) throw new RuntimeException("Tree is empty");
        BSTNode<T> node = root;
        while (node.right != null) node = node.right;
        return node.data;
    }

    // ------------------------------------------------------------- traversals
    public void inorder()   { inorder(root);   System.out.println(); }
    public void preorder()  { preorder(root);  System.out.println(); }
    public void postorder() { postorder(root); System.out.println(); }

    private void inorder(BSTNode<T> node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    private void preorder(BSTNode<T> node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    private void postorder(BSTNode<T> node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    // ------------------------------------------------------------ display (tree)
    // Sideways view: right subtree at top, root at left margin, left subtree at
    // bottom.  Each level is indented 4 spaces — matches the textbook style.
    public void display() {
        display(root, 0);
    }

    private void display(BSTNode<T> node, int level) {
        if (node == null) return;
        display(node.right, level + 1);
        for (int i = 0; i < level; i++) System.out.print("    ");
        System.out.println(node.data);
        display(node.left, level + 1);
    }

    // ------------------------------------------------------------------ height
    public int height() {
        return height(root);
    }

    private int height(BSTNode<T> node) {
        if (node == null) return -1;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    // ------------------------------------------------------------------- misc
    public boolean isEmpty() { return root == null; }

    public int size() { return size(root); }

    private int size(BSTNode<T> node) {
        if (node == null) return 0;
        return 1 + size(node.left) + size(node.right);
    }

    // --------------------------------------------------- simple demo / driver
    public static void main(String[] args) {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) bst.insert(v);

        System.out.print("Inorder:   "); bst.inorder();
        System.out.print("Preorder:  "); bst.preorder();
        System.out.print("Postorder: "); bst.postorder();
        System.out.println("Height: "  + bst.height());
        System.out.println("Size:   "  + bst.size());
        System.out.println("Min:    "  + bst.minimum());
        System.out.println("Max:    "  + bst.maximum());
        System.out.println("Search 40: " + bst.search(40));
        System.out.println("Search 99: " + bst.search(99));

        bst.delete(30);
        System.out.print("After deleting 30: "); bst.inorder();
    }
}
