package p1_merge;

public class MergeApp {
	
	public static void main(String[] args) {
		int[] arrA = {12, 16, 56, 61, 78};
		int[] arrB = {1, 3, 7, 19, 34, 68};
		int sizeA = arrA.length;
		int sizeB = arrB.length;
		
		int length = sizeA + sizeB;
		int[] arrC = new int[length];
		
		
		merge(arrA, sizeA, arrB, length, sizeB, arrC);
		
		display(arrA, sizeA);
		display(arrB, sizeB);
		display(arrC, length);
	}

	private static void display(int[] theArr, int length) {
		for (int i = 0; i < length; i++) {
			System.out.print(theArr[i] + " ");
		}
		System.out.println();
	}

	private static void merge(int[] arrA, int sizeA, int[] arrB, int length, int sizeB, int[] arrC) {
		int aIndex = 0, bIndex = 0, cIndex = 0;
		
		// neither array is finished
		while(aIndex < sizeA && bIndex < sizeB) {
			if (arrA[aIndex] < arrB[bIndex]) {
				arrC[cIndex++] = arrA[aIndex++];
			} else {
				arrC[cIndex++] = arrB[bIndex++];
			}
		}
		
		// array B is finished
		while (aIndex < sizeA) {
			arrC[cIndex++] = arrA[aIndex++];
		}
		
		// array A is finished
		while(bIndex < sizeB) {
			arrC[cIndex++] = arrB[bIndex++];
		}
	}

}