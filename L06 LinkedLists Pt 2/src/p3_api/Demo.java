package p3_api;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class Demo {

	public static void main(String[] args) {
		LinkedList<String> list1 = new LinkedList<>();
		
		list1.addFirst("A");
//		System.out.println(list1);
		list1.addFirst("B");
//		System.out.println(list1);
		list1.addFirst("C");
//		System.out.println(list1);
		list1.addLast("D");
//		System.out.println(list1);
		list1.addLast("E");
//		System.out.println(list1);
		list1.add("F");
//		System.out.println(list1);
		
		list1.addAll(Arrays.asList("AA", "BB", "CC"));
		
		System.out.println(list1);
		
		list1.remove();
		System.out.println(list1);
		
		String str = list1.get(2);
		
		System.out.println(str);
		
//		list1.forEach((s) -> System.out.print(s + " "));
//		list1.forEach(System.out::print); // messy
//		System.out.println();
//		list1.forEach(Demo::printOneLine);
		
//		System.out.println(list1.getClass());
//		
//		list1.removeIf((s) -> s.startsWith("A"));
//		System.out.println(list1);
		
		Iterator it1 = list1.iterator();
		ListIterator it2 = list1.listIterator();
//		
//		while (it1.hasNext()) {
//			System.out.println(it1.next());
//		}
//		for (int i = 0 ; i < 4 ; i++ ) {
//			it1.next();
//		}
		System.out.println(it1.next());
		System.out.println(it1.next());
		System.out.println(it1.next());
		
	}
	
	public static void printOneLine(String s) {
		System.out.print(s + " ");
	}

}
