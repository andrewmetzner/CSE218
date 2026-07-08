package p2_quickSort;

public class ArrayIns {
	private long[] arr;
	private int nElems;
	
	public ArrayIns (int max) {
		arr = new long[max];
		nElems = 0;
	}
	
	public void quickSort() {
		recQuickSort(0, nElems - 1);
	}
	
	// lower bound , upper bound
	public void recQuickSort(int left, int right) {
		if (right - left <= 0 ) {
			return;
		} else {
			long pivot = arr[right];
			int partition = partitionIt(left, right, pivot);
			recQuickSort(left, partition - 1);
			recQuickSort(partition + 1, right);
		}
	}
	
	public int partitionIt(int left, int right, long pivot) {
	    int leftPtr = left - 1;
	    int rightPtr = right;
	    
	    while (true) {
	        while (arr[++leftPtr] < pivot) {
	            // no-op
	        } // escape when you encounter value that is greater than pivot value
	        
	        while (rightPtr > left && arr[--rightPtr] > pivot) {
	            // no-op
	        } // escape when you encounter value that is smaller than pivot value
	        
	        if (leftPtr >= rightPtr) {
	            break;
	        } else {
	            swap(leftPtr, rightPtr);
	        }
	    }
	    swap(leftPtr, right); // add this line to PartIt for quickSort full
	    return leftPtr;
	}
	
	public int size() {
		return nElems;
	}
	
	private void swap(int leftPtr, int rightPtr) {
		long temp = arr[leftPtr];
		arr[leftPtr] = arr[rightPtr];
		arr[rightPtr] = temp;
	}

	public void insert (long value) {
		arr[nElems++] = value;
	}
	
	public void display () {
		for (int i = 0; i < nElems; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}
}
