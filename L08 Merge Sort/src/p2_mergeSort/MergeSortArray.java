package p2_mergeSort;

public class MergeSortArray {
	private long[] theArray;
	private int nItems;
	
	public MergeSortArray(int maxSize) {
		theArray = new long[maxSize];
		nItems = 0;
	}
	
	public void mergeSort() {
		long[] workSpace = new long[nItems]; // requires space complexity of n
		recMergeSort(workSpace, 0, nItems - 1); // recursive merge sort method call
	}
	
	private void recMergeSort(long[] workSpace, int lowerBound, int upperBound) {
		// starting index: lowerBound , ending index: upperBound
		if (lowerBound == upperBound) { // base case
			return;
		} else { 
			int mid = ( lowerBound + upperBound ) / 2; // find midpoint
			recMergeSort(workSpace, lowerBound, mid); // sort low half
			recMergeSort(workSpace, mid + 1, upperBound); // sort high half
			merge(workSpace, lowerBound, mid + 1, upperBound); // merge them
		}
	}
	
	// lowPtr: starting point of the low-half subarray
	// highPtr: starting point of the high-half subarray
	// upperBound: upperBound of the high-half 
	private void merge (long[] workSpace, int lowPtr, int highPtr, int upperBound) {
		int j = 0; // workspace index
		int lowerBound = lowPtr;
		int mid = highPtr - 1;
		int n = upperBound - lowerBound + 1; // num of Data items
		
		// neither subarray is done
		while (lowPtr <= mid && highPtr <= upperBound) { 
			if (theArray[lowPtr] <= theArray[highPtr]) { // array stable
//			if (theArray[lowPtr] < theArray[highPtr]) { // array unstable	
				workSpace[j++] = theArray[lowPtr++];
			} else {
				workSpace[j++] = theArray[highPtr++];
			}
		}
		
		// the high-half is done
		while (lowPtr <= mid) {
			workSpace[j++] = theArray[lowPtr++];
		}
		
		// the low-half is done
		while (highPtr <= upperBound) {
			workSpace[j++] = theArray[highPtr++];
		}
		
		// copy data from workSpace into original array theArray
		for (j = 0; j < n; j++) {
			theArray[lowerBound + j] = workSpace[j];
		}
	}

	public void insert(long value) {
		theArray[nItems++] = value; 
	}
	
	public void display() {
		for (int i = 0; i < nItems; i++) {
			System.out.print(theArray[i] + " ");
		}
		System.out.println();
	}
	
}
