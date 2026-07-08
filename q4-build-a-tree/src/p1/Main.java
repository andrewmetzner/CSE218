package p1; 

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    	boolean autoPrint = false;
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Heap Type:");
        System.out.println("1. Min Heap");
        System.out.println("2. Max Heap");
        int choice = sc.nextInt();

        Heap heap = new Heap(choice == 1);

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Insert");
            System.out.println("2. Extract Root");
            System.out.println("3. Display Array");
            System.out.println("4. Display Tree");
            System.out.println("5. Toggle Auto Print");
            System.out.println("6. Exit");

            int option = sc.nextInt();

            switch (option) {
            case 1:
                System.out.print("Enter value: ");
                int val = sc.nextInt();
                heap.insert(val);
                if (autoPrint) heap.displayTree();
                break;

            case 2:
                try {
                    int root = heap.extractRoot();
                    System.out.println("Removed root: " + root);
                    if (autoPrint) heap.displayTree();
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
                break;

            case 3:
                heap.display();
                break;

            case 4:
                heap.displayTree();
                break;

            case 5:
                autoPrint = !autoPrint;
                System.out.println("Auto Print is now: " + (autoPrint ? "ON" : "OFF"));
                break;

            case 6:
                System.out.println("Goodbye!");
                return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}