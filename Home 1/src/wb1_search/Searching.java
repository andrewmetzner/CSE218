package wb1_search;

import java.util.Arrays;
import java.util.HashMap;

public class Searching {
	
	// O(1) 
	public String getDirect(HashMap<Integer, String> hashMap, int key) {
	    return hashMap.get(key);
	}
	
	
	// O(log n)
	public int binarySearch(int[] arr, int target) {
	    int low = 0, high = arr.length - 1;
	    while (low <= high) {
	        int mid = low + (high - low) / 2;
	        if (arr[mid] == target) return mid;
	        if (arr[mid] < target) low = mid + 1;
	        else high = mid - 1;
	    }
	    return -1;
	}
	
	// O(n)
	public boolean linearSearch(int[] arr, int target) {
	    for (int num : arr) {
	        if (num == target) return true;
	    }
	    return false;
	}
	
	// O(n log n)
	public void sortAndSearch(int[] arr) {
	    Arrays.sort(arr);
	}
	
	// O(n^2)
	public void findDuplicates(int[] arr) {
	    for (int i = 0; i < arr.length; i++) {
	        for (int j = i + 1; j < arr.length; j++) {
	            if (arr[i] == arr[j]) {
	                System.out.println("Duplicate: " + arr[i]);
	            }
	        }
	    }
	}
	
}
