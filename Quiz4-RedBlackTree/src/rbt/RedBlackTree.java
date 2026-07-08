package rbt;

public class RedBlackTree<T extends Comparable<T>> {

    private static final boolean RED   = true;
    private static final boolean BLACK = false;

    private RBTNode<T> nil;  // sentinel leaf
    private RBTNode<T> root;

    public RedBlackTree() {
        nil = new RBTNode<>(null);
        nil.isRed = BLACK;
        nil.left = nil.right = nil.parent = nil;
        root = nil;
    }

    // ------------------------------------------------------------------ insert
    public void insert(T data) {
        RBTNode<T> z = new RBTNode<>(data);
        z.left = z.right = z.parent = nil;
        z.isRed = RED;

        RBTNode<T> y = nil, x = root;
        while (x != nil) {
            y = x;
            int cmp = data.compareTo(x.data);
            if      (cmp < 0) x = x.left;
            else if (cmp > 0) x = x.right;
            else return; // duplicate — ignore
        }
        z.parent = y;
        if (y == nil)                           root = z;
        else if (data.compareTo(y.data) < 0)    y.left  = z;
        else                                     y.right = z;

        insertFixup(z);
    }

    private void insertFixup(RBTNode<T> z) {
        while (z.parent.isRed == RED) {
            if (z.parent == z.parent.parent.left) {
                RBTNode<T> y = z.parent.parent.right; // uncle
                if (y.isRed == RED) {                  // case 1
                    z.parent.isRed         = BLACK;
                    y.isRed                = BLACK;
                    z.parent.parent.isRed  = RED;
                    z = z.parent.parent;
                } else {
                    if (z == z.parent.right) {         // case 2
                        z = z.parent;
                        rotateLeft(z);
                    }
                    z.parent.isRed        = BLACK;     // case 3
                    z.parent.parent.isRed = RED;
                    rotateRight(z.parent.parent);
                }
            } else {
                RBTNode<T> y = z.parent.parent.left;  // uncle (mirror)
                if (y.isRed == RED) {                  // case 1
                    z.parent.isRed         = BLACK;
                    y.isRed                = BLACK;
                    z.parent.parent.isRed  = RED;
                    z = z.parent.parent;
                } else {
                    if (z == z.parent.left) {          // case 2
                        z = z.parent;
                        rotateRight(z);
                    }
                    z.parent.isRed        = BLACK;     // case 3
                    z.parent.parent.isRed = RED;
                    rotateLeft(z.parent.parent);
                }
            }
        }
        root.isRed = BLACK;
    }

    // ------------------------------------------------------------------ delete
    public void delete(T data) {
        RBTNode<T> z = findNode(data);
        if (z == nil) return;

        RBTNode<T> y = z;
        boolean yOriginalColor = y.isRed;
        RBTNode<T> x;

        if (z.left == nil) {
            x = z.right;
            transplant(z, z.right);
        } else if (z.right == nil) {
            x = z.left;
            transplant(z, z.left);
        } else {
            y = minimum(z.right);
            yOriginalColor = y.isRed;
            x = y.right;
            if (y.parent == z) {
                x.parent = y;
            } else {
                transplant(y, y.right);
                y.right = z.right;
                y.right.parent = y;
            }
            transplant(z, y);
            y.left = z.left;
            y.left.parent = y;
            y.isRed = z.isRed;
        }
        if (yOriginalColor == BLACK) deleteFixup(x);
    }

    private void deleteFixup(RBTNode<T> x) {
        while (x != root && x.isRed == BLACK) {
            if (x == x.parent.left) {
                RBTNode<T> w = x.parent.right;
                if (w.isRed == RED) {                          // case 1
                    w.isRed = BLACK;
                    x.parent.isRed = RED;
                    rotateLeft(x.parent);
                    w = x.parent.right;
                }
                if (w.left.isRed == BLACK && w.right.isRed == BLACK) { // case 2
                    w.isRed = RED;
                    x = x.parent;
                } else {
                    if (w.right.isRed == BLACK) {              // case 3
                        w.left.isRed = BLACK;
                        w.isRed = RED;
                        rotateRight(w);
                        w = x.parent.right;
                    }
                    w.isRed = x.parent.isRed;                  // case 4
                    x.parent.isRed = BLACK;
                    w.right.isRed  = BLACK;
                    rotateLeft(x.parent);
                    x = root;
                }
            } else {
                RBTNode<T> w = x.parent.left;
                if (w.isRed == RED) {                          // case 1 (mirror)
                    w.isRed = BLACK;
                    x.parent.isRed = RED;
                    rotateRight(x.parent);
                    w = x.parent.left;
                }
                if (w.right.isRed == BLACK && w.left.isRed == BLACK) { // case 2
                    w.isRed = RED;
                    x = x.parent;
                } else {
                    if (w.left.isRed == BLACK) {               // case 3
                        w.right.isRed = BLACK;
                        w.isRed = RED;
                        rotateLeft(w);
                        w = x.parent.left;
                    }
                    w.isRed = x.parent.isRed;                  // case 4
                    x.parent.isRed = BLACK;
                    w.left.isRed   = BLACK;
                    rotateRight(x.parent);
                    x = root;
                }
            }
        }
        x.isRed = BLACK;
    }

    // ------------------------------------------------------------------ search
    public boolean search(T data) {
        return findNode(data) != nil;
    }

    private RBTNode<T> findNode(T data) {
        RBTNode<T> curr = root;
        while (curr != nil) {
            int cmp = data.compareTo(curr.data);
            if      (cmp < 0) curr = curr.left;
            else if (cmp > 0) curr = curr.right;
            else              return curr;
        }
        return nil;
    }

    // --------------------------------------------------------------- min / max
    public T minimum() {
        if (root == nil) throw new RuntimeException("Tree is empty");
        return minimum(root).data;
    }

    private RBTNode<T> minimum(RBTNode<T> node) {
        while (node.left != nil) node = node.left;
        return node;
    }

    public T maximum() {
        if (root == nil) throw new RuntimeException("Tree is empty");
        RBTNode<T> node = root;
        while (node.right != nil) node = node.right;
        return node.data;
    }

    // ------------------------------------------------------------- traversals
    public void inorder()   { inorder(root);   System.out.println(); }
    public void preorder()  { preorder(root);  System.out.println(); }
    public void postorder() { postorder(root); System.out.println(); }

    private void inorder(RBTNode<T> node) {
        if (node == nil) return;
        inorder(node.left);
        System.out.print(node.data + (node.isRed ? "(R)" : "(B)") + " ");
        inorder(node.right);
    }

    private void preorder(RBTNode<T> node) {
        if (node == nil) return;
        System.out.print(node.data + (node.isRed ? "(R)" : "(B)") + " ");
        preorder(node.left);
        preorder(node.right);
    }

    private void postorder(RBTNode<T> node) {
        if (node == nil) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + (node.isRed ? "(R)" : "(B)") + " ");
    }

    // ------------------------------------------------------------ display (tree)
    // Sideways view: right subtree at top, root at left margin, left subtree at
    // bottom.  Each level is indented 4 spaces — matches the textbook style.
    // Nodes are labelled value(R) for red and value(B) for black.
    public void display() {
        display(root, 0);
    }

    private void display(RBTNode<T> node, int level) {
        if (node == nil) return;
        display(node.right, level + 1);
        for (int i = 0; i < level; i++) System.out.print("    ");
        System.out.println(node.data + (node.isRed ? "(R)" : "(B)"));
        display(node.left, level + 1);
    }

    // ------------------------------------------------------------------ height
    public int height() { return height(root); }

    private int height(RBTNode<T> node) {
        if (node == nil) return -1;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    public int blackHeight() { return blackHeight(root); }

    private int blackHeight(RBTNode<T> node) {
        if (node == nil) return 0;
        int bh = blackHeight(node.left);
        return node.isRed == BLACK ? bh + 1 : bh;
    }

    // --------------------------------------------------------------- rotations
    private void rotateLeft(RBTNode<T> x) {
        RBTNode<T> y = x.right;
        x.right = y.left;
        if (y.left != nil) y.left.parent = x;
        y.parent = x.parent;
        if      (x.parent == nil)        root = y;
        else if (x == x.parent.left)     x.parent.left  = y;
        else                             x.parent.right = y;
        y.left   = x;
        x.parent = y;
    }

    private void rotateRight(RBTNode<T> x) {
        RBTNode<T> y = x.left;
        x.left = y.right;
        if (y.right != nil) y.right.parent = x;
        y.parent = x.parent;
        if      (x.parent == nil)        root = y;
        else if (x == x.parent.right)    x.parent.right = y;
        else                             x.parent.left  = y;
        y.right  = x;
        x.parent = y;
    }

    // ---------------------------------------------------------------- helpers
    private void transplant(RBTNode<T> u, RBTNode<T> v) {
        if      (u.parent == nil)        root = v;
        else if (u == u.parent.left)     u.parent.left  = v;
        else                             u.parent.right = v;
        v.parent = u.parent;
    }

    public boolean isEmpty() { return root == nil; }

    public int size() { return size(root); }

    private int size(RBTNode<T> node) {
        if (node == nil) return 0;
        return 1 + size(node.left) + size(node.right);
    }

    // --------------------------------------------------- simple demo / driver
    public static void main(String[] args) {
        RedBlackTree<Integer> rbt = new RedBlackTree<>();
        int[] values = {10, 20, 30, 15, 25, 5, 1};
        for (int v : values) rbt.insert(v);

        System.out.print("Inorder:      "); rbt.inorder();
        System.out.print("Preorder:     "); rbt.preorder();
        System.out.print("Postorder:    "); rbt.postorder();
        System.out.println("Height:       " + rbt.height());
        System.out.println("Black-height: " + rbt.blackHeight());
        System.out.println("Size:         " + rbt.size());
        System.out.println("Min:          " + rbt.minimum());
        System.out.println("Max:          " + rbt.maximum());
        System.out.println("Search 15:    " + rbt.search(15));
        System.out.println("Search 99:    " + rbt.search(99));

        rbt.delete(20);
        System.out.print("After deleting 20: "); rbt.inorder();
    }
}
