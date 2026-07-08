package p1;

public class RangeSum {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
		System.out.println(rangeSum(arr, 0, arr.length - 1));
//		System.out.println(rangeSum(arr, 1, 3));
		System.out.println(rangeSum(arr));
	}
	
	private static int rangeSum(int[] arr) {
		return rangeSum(arr, 0, arr.length - 1);
	}

	private static int rangeSum(int[] arr, int start, int end) {
		if (start > end) {
			return 0;
		} else {
			return arr[start] + rangeSum(arr, start + 1, end);
		}
	}


}
