package p2;

import java.util.ArrayList;

public class WildCard {
	
	public static void main(String[] args) {
		
	}
	
	public static void printList(ArrayList<?> list) {
		for (Object obj : list)  {
			System.out.println(obj);
		}
	}
	
	// PECS -- Producer Extends, Consumer Super
	
	public static double sum(ArrayList<? extends Number> list) { // upper bounded constraint
		double total = 0; 
//		list.add(10); // cannot do this because subtype could be double or anything else 
		for (Number n : list) {
			total += n.doubleValue(); // list is a Producer
		}
		return total;
	}
	
	public static void addNumbers(ArrayList<? super Integer> list) {// lower bounded constraint
		list.add(10);
		list.add(20);
	}
}
