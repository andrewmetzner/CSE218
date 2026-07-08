package p2_dynamic_programming;

import java.util.HashMap;

// regular recursive implementation without using dynamic programming
// time complexity : 2^n
// space complexity : n

public class Fibonacci {
	private static HashMap<Integer, Integer> memo = new HashMap<>(); 
	
	public static void main(String[] args) {
		System.out.println(fib(5));
	}
	
	// tabulation: time complexity n, space complexity : O(n)
	private static int fib (int n) { // tabulation, avoid recursion , bottom up
		if (n <= 1) {
			return n;
		}
		int[] dp = new int[n + 1];
		dp[0] = 0;
		dp[1] = 1;
		for (int i = 2; i <= n; i++) {
			dp[i] = dp[i - 1] + dp[i - 2];
		}
		return dp[n];
	}
	
	// time complex 1, space complex 1
//	private static int fib(int n) { // Tabulation with O(1) space
//	    if (n <= 1) {
//	        return n;
//	    }
//
//	    int prev2 = 0; // fib(0)
//	    int prev1 = 1; // fib(1)
//
//	    for (int i = 2; i <= n; i++) {
//	        int current = prev1 + prev2;
//	        prev2 = prev1;
//	        prev1 = current;
//	    }
//
//	    return prev1;
//	}

//	private static int fib(int n) { // memoization
//		if (n <= 1) {
//			return n;
//		}
//		if (memo.containsKey(n)) {
//			return memo.get(n);
//		}
//		int result = fib(n - 1) + fib (n - 2);
//		memo.put(n, result);
//		return result;
//	}

}
