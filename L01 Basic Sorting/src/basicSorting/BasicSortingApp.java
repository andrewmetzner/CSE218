package basicSorting;

public class BasicSortingApp {

	public static void main(String[] args) {
		BasicSorting arr = new BasicSorting(100);
//		arr.insert(50);
//		arr.insert(20);
//		arr.insert(80);
//		arr.insert(60);
//		arr.insert(90);
//		arr.insert(10);
//		arr.insert(30);
//		arr.insert(40);
//		arr.insert(70);
		
		arr.insert(77);
		arr.insert(99);
		arr.insert(44);
		arr.insert(55);
		arr.insert(22);
		arr.insert(88);
		arr.insert(11);
		arr.insert(0);
		arr.insert(66);
		arr.insert(33);
		
		arr.display();
		arr.bubbleSort();
//		arr.selectionSort();
//		arr.insertionSort();
		arr.display();
		
		
		
	}

}
