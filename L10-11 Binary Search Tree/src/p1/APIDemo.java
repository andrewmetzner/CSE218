package p1;

import java.util.TreeMap;
import java.util.TreeSet;

public class APIDemo {

	public static void main(String[] args) {
		// key is Integer
//		TreeMap<String, Integer> treeMap = new TreeMap<>();
//		treeMap.put("M", 100);
//		treeMap.put("G", 200);
//		treeMap.put("Z", 50);
//		treeMap.put("K", 300);
//		treeMap.put("B", 600);
//		treeMap.put("Z", 100);
//		
//		System.out.println(treeMap.get("Z"));

		TreeSet<String> treeSet = new TreeSet<>();
		treeSet.add("M");
		treeSet.add("F");
		treeSet.add("G");
		treeSet.add("A");
		treeSet.add("K");
		treeSet.add("S");
		treeSet.add("Y");
		treeSet.add("N");
		treeSet.add("A"); // not going to be add, no Key
		
		for(String s : treeSet) { System.out.println(s); }
	}

}
