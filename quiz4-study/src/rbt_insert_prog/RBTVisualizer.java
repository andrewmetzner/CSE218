package rbt_insert_prog;

import java.util.Scanner;

enum Color { RED, BLACK }

class Node {
    String name;
    Node left, right, parent;
    Color color;

    Node(String name) {
        this.name = name;
        this.color = Color.RED; // New nodes are always Red
    }
}

public class RBTVisualizer {
    private Node root;
    private final Node TNULL; // Leaf nodes are conceptually Black

    public RBTVisualizer() {
        TNULL = new Node("");
        TNULL.color = Color.BLACK;
        root = TNULL;
    }

    // --- Fix-up Logic ---
    private void fixInsert(Node k) {
        Node u;
        while (k.parent.color == Color.RED) {
            if (k.parent == k.parent.parent.right) {
                u = k.parent.parent.left; // uncle
                if (u.color == Color.RED) {
                    // Case: Uncle is Red -> Recolor
                    u.color = Color.BLACK;
                    k.parent.color = Color.BLACK;
                    k.parent.parent.color = Color.RED;
                    k = k.parent.parent;
                } else {
                    if (k == k.parent.left) {
                        // Case: Triangle -> Right Rotate
                        k = k.parent;
                        rightRotate(k);
                    }
                    // Case: Line -> Left Rotate + Recolor
                    k.parent.color = Color.BLACK;
                    k.parent.parent.color = Color.RED;
                    leftRotate(k.parent.parent);
                }
            } else {
                u = k.parent.parent.right; // uncle

                if (u.color == Color.RED) {
                    u.color = Color.BLACK;
                    k.parent.color = Color.BLACK;
                    k.parent.parent.color = Color.RED;
                    k = k.parent.parent;
                } else {
                    if (k == k.parent.right) {
                        k = k.parent;
                        leftRotate(k);
                    }
                    k.parent.color = Color.BLACK;
                    k.parent.parent.color = Color.RED;
                    rightRotate(k.parent.parent);
                }
            }
            if (k == root) break;
        }
        root.color = Color.BLACK;
    }

    // --- Rotations ---
    private void leftRotate(Node x) {
        System.out.println(">> Left Rotate at " + x.name);
        Node y = x.right;
        x.right = y.left;
        if (y.left != TNULL) y.left.parent = x;
        y.parent = x.parent;
        if (x.parent == null) root = y;
        else if (x == x.parent.left) x.parent.left = y;
        else x.parent.right = y;
        y.left = x;
        x.parent = y;
    }

    private void rightRotate(Node x) {
        System.out.println(">> Right Rotate at " + x.name);
        Node y = x.left;
        x.left = y.right;
        if (y.right != TNULL) y.right.parent = x;
        y.parent = x.parent;
        if (x.parent == null) root = y;
        else if (x == x.parent.right) x.parent.right = y;
        else x.parent.left = y;
        y.right = x;
        x.parent = y;
    }

    public void insert(String name) {
        Node node = new Node(name);
        node.parent = null;
        node.left = TNULL;
        node.right = TNULL;

        Node y = null;
        Node x = this.root;

        while (x != TNULL) {
            y = x;
            if (node.name.compareTo(x.name) < 0) x = x.left;
            else x = x.right;
        }

        node.parent = y;
        if (y == null) root = node;
        else if (node.name.compareTo(y.name) < 0) y.left = node;
        else y.right = node;

        if (node.parent == null) {
            node.color = Color.BLACK;
            return;
        }
        if (node.parent.parent == null) return;

        fixInsert(node);
    }

    public void printTree(Node node, String indent, String position) {
        if (node != TNULL) {
            System.out.print(indent);
            
            // Custom labels for Root, Left, and Right
            if (position.equals("ROOT")) {
                System.out.print("[Root]--");
            } else if (position.equals("L")) {
                System.out.print(" L---- ");
            } else {
                System.out.print(" R---- ");
            }

            String c = (node.color == Color.RED) ? "(R)" : "(B)";
            System.out.println(node.name + " " + c);

            // Update indent for children
            String newIndent = indent + (position.equals("ROOT") ? "       " : (position.equals("L") ? "|      " : "       "));
            
            printTree(node.left, newIndent, "L");
            printTree(node.right, newIndent, "R");
        }
    }

    public static void main(String[] args) {
        RBTVisualizer tree = new RBTVisualizer();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter names (type 'exit' to stop):");
        while (true) {
            System.out.print("Insert: ");
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("exit")) break;
            
            tree.insert(input);
            System.out.println("Current Tree Structure:");
            tree.printTree(tree.root, "", "ROOT");
            System.out.println("-------------------------");
        }
        sc.close();
    }
}