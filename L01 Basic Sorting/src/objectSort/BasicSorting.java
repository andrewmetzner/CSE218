package objectSort;

import java.util.Comparator;

public class BasicSorting {
	private Student[] a;
	private int nElems;
	
	public BasicSorting(int maxSize) {
		a = new Student[maxSize];
		nElems = 0;
	}
	
	public void insert(Student value) {
		a[nElems++] = value;
	}
	
	public void display() {
		for(int i = 0; i < nElems; i++) {
			System.out.println(a[i] + " ");
		}
		System.out.println();
	}
	
	public void insertionSort() {
		int in;
		int out;
		for(out = 1; out < nElems; out++) {
			Student temp = a[out];
			in = out;
			while(in > 0 && a[in - 1].compareTo(temp) > 0) {
				a[in] = a[in - 1];
				in--;
			}
			a[in] = temp;	
			
		}
	}
	
	public void selectionSort() {
		int out;
		int in;
		int min;
		
		for(out =0 ; out < nElems-1 ; out++) {
			min = out;
			for(in = out +1; in < nElems; in++) {
				if(a[in].compareTo(a[min]) < 0) {
					min = in;
				}
			}
			
			swap(out, min);
		}
	}

	public void bubbleSort(Comparator<Student> comp) {
		int out;
		int in;
		
		for(out = nElems - 1; out > 1; out--) {
			for (in = 0; in < out; in++) {
				if (comp.compare(a[in], a[in+1]) > 0) {
					swap(in, out);
				}
			}
		}
	}
	
	public void bubbleSort() {
		int out;
		int in;
		
		for(out = nElems - 1; out > 1; out--) {
			for (in = 0; in < out; in++) {
				if (a[in].compareTo(a[in + 1]) > 0) {
					swap(in, out);
				}
			}
		}
	}
	
	public void swap(int in, int out) {
		Student temp = a[in];
		a[in] = a[out];
		a[out] = temp;
	}
	
 }
