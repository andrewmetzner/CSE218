package p1;

public class BinarySearchApp {

	public static void main(String[] args) {
		int[] arr = {2, 4, 7, 9, 12, 24, 26, 30};
		int find = 9;
		
		// call method binarySearch, parameter: arr, start of index, end of index, value we look for
		System.out.println("Index is: " + binarySearch(arr, 0, arr.length-1, find));
		System.out.println(binarySearch(arr, 30));
	}
	
	private static int binarySearch(int[] arr, int key) { //wrapper method
		return binarySearch(arr, 0, arr.length - 1, key);
	}

	private static int binarySearch(int[] arr, int start, int end, int key) {
		if (start > end) {
			return -1;
		}
		
		int mid = start + end / 2; // middle point
		
		if (arr[mid] == key) {
			return mid;
		} else if (arr[mid] < key) {
			start = mid + 1;
		} else {
			end = mid - 1;
		}
		
		return binarySearch(arr, start,  end, key);
	}

}
