package wb2_objectSort;

public class App {
	
	public static void main(String[] args) {
	    BasicSorting basket = new BasicSorting(10);

	    basket.insert(new Card(10, "H"));
	    basket.insert(new Card(2, "S"));
	    basket.insert(new Card(10, "C"));
	    basket.insert(new Card(5, "D"));
	    basket.insert(new Card(7, "D"));
	    basket.insert(new Card(9, "D"));
	    basket.insert(new Card(6, "D"));

	    System.out.println("Original:");
	    basket.display();
	    
	    System.out.println("\nSorted by rank (using Rank Comparator):");
	    basket.insertionSort(new RankComparator());
	    basket.display();

	    System.out.println("\nSorted by Suit (using Suit Comparator):");
	    basket./*bubble*/selectionSort(new SuitComparator());
	    basket.display();

	    System.out.println("\nSorted by Suit then Rank:");
	    basket./*bubble*/selectionSort(new SuitRankComparator());
	    basket.display();
	}
}
