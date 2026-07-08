package wb2_sorters_primitive;

public class App {

	public static void main(String[] args) {
		int maxSize = 100;
		Sorting arr = new Sorting(maxSize);
		
		arr.insert(77);
		arr.insert(99);
		arr.insert(44);
		arr.insert(55);
		arr.insert(22);
		arr.insert(88);
		arr.insert(11);
		arr.insert(00);
		arr.insert(66);
		arr.insert(33);// insert 10 items
		
		arr.display();// display items
		
//		arr.bubbleSort();// bubble sort them
		arr.selectionSort();
		
		arr.display();
	}

}
