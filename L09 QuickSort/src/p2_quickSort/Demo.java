package p2_quickSort;

public class Demo {

	public static void main(String[] args) {
		ArrayIns arr = new ArrayIns(100);
		arr.insert(30);
		arr.insert(7);
		arr.insert(9);
		arr.insert(40);
		arr.insert(20);
		arr.insert(8);
		arr.insert(10);
		arr.insert(5);
		arr.insert(6);
		arr.display();
		arr.quickSort();
		arr.display();
	}

}
