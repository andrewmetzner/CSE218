package p2;

import java.util.ArrayList;

public class WildCardTrial {
	
	public static void main(String[] args) {
		// Generics will never deal with primitive type, has to be reference type
		// use Integer, Double
		// No <Item> is very generous, anything in the array list
		
//		ArrayList<String> list = new ArrayList<>();
		// ? is wild card, it can be any type
		
		// sets lower bound
		ArrayList<? super Integer> wild = new ArrayList<>(); // ? means anything as long as it is subtype
		wild.add(1);
		wild.add(2);
		wild.add(3);
		
		System.out.println(wild);
		
		ArrayList<? super Person> wild2 = new ArrayList<>(); // ? means anything as long as it is subtype
		wild2.add(new Student("1", "M", 1.1));
		wild2.add(new Person("2"));
		wild2.add(new Student("3", "M", 1.1));
		
		System.out.println(wild2);
		
		
		
	}
}
