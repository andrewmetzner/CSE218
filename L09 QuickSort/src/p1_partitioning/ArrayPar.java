package p1_partitioning;

public class ArrayPar {
	private long[] arr;
	private int nElems;
	
	public ArrayPar (int max) {
		arr = new long[max];
		nElems = 0;
	}
	
//	public int partitionIt(int left, int right, long pivot) {
//		int leftPtr = left -1;
//		int rightPtr = right +1;
//		
//		while (true) {
//			while (leftPtr < right && arr[++leftPtr] < pivot) {
//				; // no-op
//			} // escape when you encounter value that is greater than pivot value
//			
//			while (rightPtr > left && arr[--right] <= pivot) {
//				; // no-op
//			} // escape when you encounter value that is smaller than pivot value
//			
//			if (leftPtr >= rightPtr) {
//				break;
//			} else {
//				swap(leftPtr, rightPtr);
//			}
//		}
//		return leftPtr;
//	}
	
	// right: Upperbound index of arr
	// left: Lowerbound index of arr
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
