package p2_mergeSort;

import java.util.Arrays;

public class Demo {

	public static void main(String[] args) {
		MergeSortArray m1 = new MergeSortArray(100);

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
		
		// API
		long arr[] = {64, 21, 33, 70, 12, 85, 44, 3};
		
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
	
	}

}
