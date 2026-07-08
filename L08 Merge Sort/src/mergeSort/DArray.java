package mergeSort;

public class DArray {
	private int[] theArr;
	private int nElems;
	
	public DArray(int max) {
		theArr = new int[max];
		nElems = 0;
	}
	
	public void insert(int val) {
		theArr[nElems] = val;
		nElems++;
	}
	
	public void display() {
		for (int i = 0; i < nElems; i++) {
			System.out.print(theArr[i] + " ");
		}
		System.out.println();
	}
	
	public void mergeSort() {
		int [] workSpace = new int[nElems];
		recMergeSort(workSpace, 0, nElems - 1);
	}
	
	private void recMergeSort(int [] workSpace, int lowerBound, int upperBound) {
		if (lowerBound == upperBound) {
			return;
		} else {
			int mid = (lowerBound + upperBound) / 2;
			recMergeSort(workSpace, lowerBound, mid);
			recMergeSort(workSpace, mid + 1, upperBound);
			merge(workSpace, lowerBound, mid + 1, upperBound);
		}
	}
	
	private void merge(int [] workSpace, int lowPtr, int highPtr, int upperBound) {
		int i = 0;
		int lowerBound = lowPtr;
		int mid = highPtr - 1;
		int n = upperBound - lowerBound + 1;
		
		while(lowPtr <= mid && highPtr <= upperBound) {
			if (theArr[lowPtr] < theArr[highPtr]) {
				workSpace[i++] = theArr[lowPtr++];
			} else {
				workSpace[i++] = theArr[highPtr++];
			}
		}
		
		while (lowPtr <= mid) {
			workSpace[i++] = theArr[lowPtr++];
		}
		
		while (highPtr <= upperBound) {
			workSpace[i++] = theArr[highPtr++];
		}
		
		for (i = 0; i < n; i++) {
			theArr[lowerBound + i] = workSpace[i];
		}
	}

}
