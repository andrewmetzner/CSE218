package p1;

import java.lang.reflect.Array; // Java reflection

// extends Comparable is not inheritance, not setting up a super class
// it sets upper bound constraint, entirely different thing

public class PQ <T extends Comparable<T>> { // set upper bound constraint
	private T[] arr;
	private  int nItems;
	private  int maxSize;
	
	public PQ (int maxSize) {
		this.maxSize = maxSize; 
		nItems = 0;
//		arr = (T[]) new Object[maxSize]; // ClassCastException
		arr = (T[]) new Comparable[maxSize];
	}

	// reflection 
	public PQ (Class clazz, int maxSize) {
		this.maxSize = maxSize;
		nItems = 0;
		arr = (T[]) Array.newInstance(clazz, maxSize);
	}
	
	public void showArray() {
	    for(int i = 0; i < nItems; i++) {
	        System.out.print(arr[i] + " ");
	    }
	    System.out.println();
	}
	
	public T remove() {
		return arr[--nItems];
	}
	
	public T peekMin() {
		return arr[nItems - 1];
	}
	
	public boolean isEmpty() {
		return nItems == 0;
	}
	
	public boolean isFull() {
		return nItems == maxSize;
	}
	
	public void insert(T value) {
		int j;
		if (nItems == 0) { // insert when arr is Empty
			arr[nItems++] = value;
		} else {
			for (j = nItems - 1; j >= 0; j--) {
				if (value.compareTo(arr[j]) > 0) {
					arr[ j + 1 ] = arr [j];
				} else {
					break;
				}
			}
			arr[j + 1] = value;
			nItems++;
		}
		
	}
	
}
