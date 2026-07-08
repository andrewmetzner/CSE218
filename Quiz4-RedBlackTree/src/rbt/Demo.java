package rbt;

public class Demo {

    public static void main(String[] args) {

        System.out.println("=== Red-Black Tree Demo ===");
        System.out.println("Node format: value(R)=red, value(B)=black\n");

        RedBlackTree<Integer> rbt = new RedBlackTree<>();

        // --- insert (triggers rotations/recoloring) ---
        System.out.println("Inserting: 10, 20, 30, 15, 25, 5, 1");
        System.out.println("(each insert maintains RBT properties via fixup)\n");
        int[] values = {10, 20, 30, 15, 25, 5, 1};
        for (int v : values) {
            rbt.insert(v);
            System.out.print("After insert " + v + ": ");
            rbt.inorder();
        }

        System.out.println();
        System.out.println("Tree structure (sideways, right subtree at top):");
        rbt.display();
        System.out.print("Inorder:      "); rbt.inorder();
        System.out.print("Preorder:     "); rbt.preorder();
        System.out.print("Postorder:    "); rbt.postorder();
        System.out.println("Size:         " + rbt.size());
        System.out.println("Height:       " + rbt.height());
        System.out.println("Black-height: " + rbt.blackHeight());
        System.out.println("Min:          " + rbt.minimum());
        System.out.println("Max:          " + rbt.maximum());

        // --- search ---
        System.out.println("\n--- Search ---");
        System.out.println("Search 15: " + rbt.search(15));
        System.out.println("Search 99: " + rbt.search(99));
        System.out.println("Search 1:  " + rbt.search(1));

        // --- delete red node ---
        System.out.println("\n--- Delete red node (1) ---");
        rbt.delete(1);
        System.out.print("Inorder: "); rbt.inorder();
        System.out.println("Black-height: " + rbt.blackHeight());

        // --- delete black node (triggers fixup) ---
        System.out.println("\n--- Delete black node (20) ---");
        rbt.delete(20);
        System.out.print("Inorder: "); rbt.inorder();
        System.out.println("Black-height: " + rbt.blackHeight());

        // --- delete more to show rebalancing ---
        System.out.println("\n--- Delete 10 ---");
        rbt.delete(10);
        System.out.print("Inorder: "); rbt.inorder();
        System.out.println("Height: " + rbt.height() + ", Black-height: " + rbt.blackHeight());

        // --- insert more to show continued rebalancing ---
        System.out.println("\n--- Insert 50, 40, 45 (right-heavy, triggers left+right rotations) ---");
        rbt.insert(50);
        rbt.insert(40);
        rbt.insert(45);
        System.out.print("Inorder: "); rbt.inorder();
        System.out.print("Preorder: "); rbt.preorder();
        System.out.println("Height: " + rbt.height() + ", Black-height: " + rbt.blackHeight());

        // --- duplicate insert (should be ignored) ---
        System.out.println("\n--- Duplicate insert (25 again) ---");
        int sizeBefore = rbt.size();
        rbt.insert(25);
        System.out.println("Size before: " + sizeBefore + ", size after: " + rbt.size() + " (no change)");

        // --- sequential insert stress test (worst case for BST, balanced for RBT) ---
        System.out.println("\n--- Sequential insert 100..109 (worst case for plain BST) ---");
        RedBlackTree<Integer> rbt2 = new RedBlackTree<>();
        for (int i = 100; i <= 109; i++) rbt2.insert(i);
        System.out.print("Inorder: "); rbt2.inorder();
        System.out.println("Height:       " + rbt2.height()      + "  (plain BST would be 9)");
        System.out.println("Black-height: " + rbt2.blackHeight());

        System.out.println("\n=== Demo Complete ===");
    }
}
