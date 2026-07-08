package wb2_sorters_primitive;

public class Sorting {
	private int [] arr;
	private int elm;
	
	public Sorting(int max) {
		arr = new int[max];
		elm=0;
	}
	
	public void insert(int v) {
		arr[elm++] = v;
	}
	
	public void display() {
		for(int i = 0; i < elm; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}
	
	public void bubbleSort() {
		int out;
		int in;
		
		for(out = elm - 1; out > 1; out--) {
			for (in = 0; in < out; in++) {
				if (arr[in] > arr[in + 1]) {
					swap(in, in+1);
				}
			}
		}
	}

	public void selectionSort() {
		int out, in, min;
		
		for (out = 0; out < elm-1; out++) {
			min = out;
			for (in = out+1; in < elm; in++) {
				if (arr[in] < arr[min]) {
					min = in;
				}
				swap(out,min);
			}
		}
	}
 	
	
	public void swap(int uno, int dos) {
		int temp = arr[uno];
		arr [uno] = arr [dos];
		arr [dos] = temp;
	}
	

}
