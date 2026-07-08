package p1;

public class IntroApp {
	public static int n = 0;
	
	public static void main(String[] args) {
		greetings();
	}

	private static void greetings() {
//		while (true) { // memory better but infinite
		if (n > 10) { // base case
			return;
		}
		System.out.println("Hi\t" + n++);
		greetings(); // StackOverflowError
//		}
	}
}
