package p1;

public class SumOfNumbers {

	public static void main(String[] args) {
		System.out.println(sumNum(10));
//		System.out.println(notRecursiveSumNum(10));
	}

	private static int sumNum(int n) {
		if (n == 0) {
			return 0;
		} else {
			return n + sumNum(n - 1);
		}
	}
	
	private static int notRecursiveSumNum(int n) {
		int total = 0;
		for (int i = n; i > 0; i--) {
			total += i;
		}
		return total;
	}

}
