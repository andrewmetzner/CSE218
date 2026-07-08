package ex_selectionSort;

public class App {

	public static void main(String[] args) {
		int[] data = {29, 10, 14, 37, 13};
		
		SelectionSortTracers sorter = new SelectionSortTracers(data);
		
		System.out.println("Initial:");
		sorter.display(-1);
		
		System.out.println("\n--- STARTING SELECTION SORT ---");
		sorter.selectionSortWithTrace();
		System.out.println("--- SORT COMPLETE ---\n");
		
		System.out.println("Final:");
		sorter.display(-1);
	}
}
