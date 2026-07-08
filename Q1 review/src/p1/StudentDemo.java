package p1;

public class StudentDemo {
    public static void main(String[] args) {
        StudentSorter sort = new StudentSorter(10);

        sort.insert("Alice", 3.5);
        sort.insert("Bob", 3.9);
        sort.insert("Charlie", 3.2);
        sort.insert("Diana", 4.0);
        sort.insert("Ethan", 3.7);

        System.out.println("--- Before Sorting ---");
        sort.display();
        
        sort.insertionSort();

        System.out.println("\n--- After Sorting (Highest GPA First) ---");
        sort.display();
    }
}