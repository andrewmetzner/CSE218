package bubble_test;

public class App {

	public static void main(String[] args) {
		int maxSize = 100;
		ChensClass arr = new ChensClass(maxSize);
		MyClass arr2 = new MyClass(maxSize);
		
		System.out.println("Chens");
		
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
		
		arr.bubbleSort();// bubble sort them
		
		arr.display();
		
		System.out.println("\nMine");
		
		arr2.insert(77);
		arr2.insert(99);
		arr2.insert(44);
		arr2.insert(55);
		arr2.insert(22);
		arr2.insert(88);
		arr2.insert(11);
		arr2.insert(00);
		arr2.insert(66);
		arr2.insert(33);// insert 10 items
		
		arr2.display();// display items
		
		arr2.bubbleSort();// bubble sort them
		
		arr2.display();
		
		
	}
	
}
