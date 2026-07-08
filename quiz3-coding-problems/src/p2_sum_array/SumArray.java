package p2_sum_array;

public class SumArray {
	
	public static int sumArray(int[] a, int n) {
		if (n <= 0) { return 0; }
		
		return sumArray(a, n-1) + a[n-1];
	}

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6 };
		int n = arr.length;
		
		System.out.println(sumArray(arr, n));
	}

}
