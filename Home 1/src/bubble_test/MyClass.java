package bubble_test;

public class MyClass {
	private int [] arr;
	private int elm;
	
	public MyClass(int max) {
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
	
	
	
	public void swap(int uno, int dos) {
		int temp = arr[uno];
		arr [uno] = arr [dos];
		arr [dos] = temp;
	}
	

}
