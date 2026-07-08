package p1_simpleLinkedLists;

public class Demo {
	
	public static void main(String[] args) {
		Student s1 = new Student("M", 1.0);
		Student s2 = new Student("A", 4.0);
		Student s3 = new Student("K", 3.0);
		Student s4 = new Student("Z", 2.5);
		
		SinglyLinkedList list = new SinglyLinkedList();
		
		list.addFirst(s1);
		list.addFirst(s2);
		list.addFirst(s3);
		list.addFirst(s4);
		
		System.out.println(list.removeFirst().data);
		
		System.out.println("Head: " + list.head.data);
		System.out.println("Tail: " + list.tail.data);
		
		System.out.println(list.size());
		
		
	}

}
