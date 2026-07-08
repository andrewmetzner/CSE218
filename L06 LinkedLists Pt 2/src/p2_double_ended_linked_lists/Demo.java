package p2_double_ended_linked_lists;

public class Demo {

	public static void main(String[] args) {
		FirstLastList myList = new FirstLastList();
		myList.insertFirst(1.1);
		myList.insertFirst(2.2);
		myList.insertFirst(3.3);
		myList.insertFirst(4.4);
		
		while(!myList.isEmpty()) {
			System.out.println(myList.deleteFirst());
		}
	}

}