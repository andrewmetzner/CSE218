package recursion;

public class SumZ {

	public static void main(String[] args) {
//		System.out.println("Result: " + recSum(3));
//		System.out.println("\n=================================\nHow math is done on stack, to see unwinding: \n");
//		System.out.println("Result: " + unwindrecSum(3));
		System.out.println("Visualization of Recursive Depth:");
	    visualizeSum(3, "");
		
	}
	
	public static int visualizeSum(int n, String indent) {
	    // 1. Winding Phase: Printing as we go deeper
	    System.out.println(indent + "Entering recSum(" + n + ")");

	    if (n <= 1) {
	        System.out.println(indent + "Base Case Reached: " + n);
	        return n;
	    }

	    // Pass an extra space to the next call to increase indentation
	    int resultFromBelow = visualizeSum(n - 1, indent + "  ");

	    // 2. Unwinding Phase: Printing as we return
	    int total = n + resultFromBelow;
	    System.out.println(indent + "Returning from recSum(" + n + ") with result: " + total);
	    
	    return total;
	}
	
	public static int recSum(int n) {
		if (n <= 1) {
			System.out.println("n: " + n);
			return n;
		}
		System.out.println("n: " + n);
		return n + recSum(n - 1);
	}
	
	// print after recursion so you can see how it is actually processed
	public static int unwindrecSum(int n) {
	    // Base Case
	    if (n <= 1) {
	        System.out.println("Base case reached: n = " + n);
	        return n;
	    }

	    // 1. "Wind up": Call the next function first
	    int resultFromBelow = unwindrecSum(n - 1);

	    // 2. "Unwind": This line only runs after recSum(n-1) returns
	    int total = n + resultFromBelow;
	    System.out.println("Returning from n = " + n + ". [" + n + " + " + resultFromBelow + " = " + total + "]");

	    return total;
	}

}
