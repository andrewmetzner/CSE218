package mergeSort;

import java.util.Arrays;

public class Main {

	public static void main(String[] args) {
		MergeSortArray<Integer> m1 = new MergeSortArray<>(100);

		m1.insert(64);
		m1.insert(21);
		m1.insert(33);
		m1.insert(70);
		m1.insert(12);
		m1.insert(85);
		m1.insert(44);
		m1.insert(3);
//		m1.insert(99);
//		m1.insert(0);
//		m1.insert(100);
//		m1.insert(36);
		
		m1.display();
		
		m1.mergeSort();
		
		m1.display();

	}

}
