package objectSort;

public class Main {

	public static void main(String[] args) {
		BasicSorting arr = new BasicSorting(100);
		
		arr.insert(new Student("M", 1.5));
		arr.insert(new Student("D", 1.0));
		arr.insert(new Student("W", 4.0));
		arr.insert(new Student("A", 3.0));
		arr.insert(new Student("B", 2.0));
		arr.insert(new Student("M", 2.5));
		
		
		arr.display();
//		arr.bubbleSort();
//		arr.selectionSort();
		arr.insertionSort();
		arr.display();
		
		
		
	}

}
