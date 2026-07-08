package mergeSort;

import java.lang.reflect.Array;

public class MergeSortArray<T extends Comparable<T>> {
	private T[] arr;
	private int nItems;
	
	public MergeSortArray(int max) {
		arr = (T[]) new Comparable[max];
		nItems = 0;
	}
	
	public MergeSortArray(int max, Class clazz) {
		nItems = 0;
		arr = (T[]) Array.newInstance(clazz, max);
	}
	
	public void mergeSort() {
		T[] ws = (T[]) new Comparable[nItems];
		recMergeSort(ws, 0, nItems - 1);
	}
	
	private void recMergeSort(T[] ws, int lowB, int uppB) {
		if (lowB >= uppB) {
			return;
		} else {
			int mid = (lowB + uppB) / 2;
			recMergeSort(ws, lowB, mid);
			recMergeSort(ws, mid + 1, uppB);
			merge(ws, lowB, mid + 1, uppB);
		}
	}
	
	private void merge(T[] ws, int lowP, int highP, int uppB) {
		int j = 0;
		int lowB = lowP;
		int mid = highP - 1;
		int n = uppB - lowB + 1;
		
		while (lowP <= mid && highP <= uppB) {
			if (arr[lowP].compareTo(arr[highP]) <= 0) {
				ws[j++] = arr[lowP++];
			} else {
				ws[j++] = arr[highP++];
			}
		}
		
		while(lowP <= mid) {
			ws[j++] = arr[lowP++];
		}
		
		while(highP <= uppB) {
			ws[j++] = arr[highP++];
		}
		
		for(j = 0; j < n; j++) {
			arr[lowB + j] = ws[j];
		}
	}
	
	public void insert(T val) {
		arr[nItems++] = val;
	}
	
	public void display() {
		for (int i = 0; i < nItems; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}
}
