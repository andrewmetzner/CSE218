package p1_simple_linked_lists;

public class Demo {

	public static void main(String[] args) {
//		LinkList<Integer, Double> list = new LinkList<>();
//		
//		list.insertFirst(22, 2.99);
//		list.insertFirst(44, 4.99);
//		
//		list.displayList();
//		
//		LinkList<String, Double> list2 = new LinkList<>();
//		
//		list2.insertFirst("A", 2.99);
//		list2.insertFirst("B", 4.99);
//		
//		list2.displayList();
//		
//		System.out.println(list2);
		
		// link list 2
		
		LinkList<String, Integer> thelist = new LinkList<>();
		thelist.insertFirst("Hello", 1);
		thelist.insertFirst("hi", 2);
		thelist.insertFirst("Bye", 3);
		thelist.insertFirst("world", 4);
		
		thelist.displayList();
		
		
	}

}
