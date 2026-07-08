package implementations_of_fibonacci;

import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		Fib f = new Fib();
		Scanner sc = new Scanner(System.in);
		
//		System.out.println(f.fib(6)); // 8
		
		System.out.print("Enter # of fibonacci to print: ");
		int end = sc.nextInt();
		
		for (int i = 0; i <= end; i++) {
			if (i == end) {
				System.out.print(f.fib(i));
			} else {
				System.out.print(f.fib(i) + ", ");
			}
		}
	}
}
