package bst;

public class Demo {

    public static void main(String[] args) {

        System.out.println("=== Binary Search Tree Demo ===\n");

        BinarySearchTree<Integer> bst = new BinarySearchTree<>();

        // --- insert ---
        System.out.println("Inserting: 50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45");
        int[] values = {50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45};
        for (int v : values) bst.insert(v);

        System.out.println("Tree structure (sideways, right subtree at top):");
        bst.display();
        System.out.print("Inorder (sorted):  "); bst.inorder();
        System.out.print("Preorder:          "); bst.preorder();
        System.out.print("Postorder:         "); bst.postorder();
        System.out.println("Size:   " + bst.size());
        System.out.println("Height: " + bst.height());
        System.out.println("Min:    " + bst.minimum());
        System.out.println("Max:    " + bst.maximum());

        // --- search ---
        System.out.println("\n--- Search ---");
        System.out.println("Search 40: " + bst.search(40));
        System.out.println("Search 99: " + bst.search(99));
        System.out.println("Search 10: " + bst.search(10));

        // --- delete leaf ---
        System.out.println("\n--- Delete leaf (10) ---");
        bst.delete(10);
        System.out.print("Inorder: "); bst.inorder();
        System.out.println("Size: " + bst.size());

        // --- delete node with one child ---
        System.out.println("\n--- Delete node with one child (20) ---");
        bst.delete(20);
        System.out.print("Inorder: "); bst.inorder();

        // --- delete node with two children ---
        System.out.println("\n--- Delete node with two children (30) ---");
        bst.delete(30);
        System.out.print("Inorder: "); bst.inorder();

        // --- delete root ---
        System.out.println("\n--- Delete root (50) ---");
        bst.delete(50);
        System.out.print("Inorder: "); bst.inorder();
        System.out.println("New root min: " + bst.minimum());
        System.out.println("New root max: " + bst.maximum());
        System.out.println("Height after deletions: " + bst.height());

        // --- duplicate insert (should be ignored) ---
        System.out.println("\n--- Duplicate insert (60 again) ---");
        int sizeBefore = bst.size();
        bst.insert(60);
        System.out.println("Size before: " + sizeBefore + ", size after: " + bst.size() + " (no change)");

        // --- string BST ---
        System.out.println("\n--- String BST ---");
        BinarySearchTree<String> strBST = new BinarySearchTree<>();
        String[] words = {"mango", "apple", "orange", "banana", "grape"};
        for (String w : words) strBST.insert(w);
        System.out.print("Inorder (alpha): "); strBST.inorder();
        System.out.println("Search 'banana': " + strBST.search("banana"));
        System.out.println("Search 'cherry': " + strBST.search("cherry"));

        System.out.println("\n=== Demo Complete ===");
    }
}
