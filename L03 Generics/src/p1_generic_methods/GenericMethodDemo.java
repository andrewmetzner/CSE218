package p1_generic_methods;

public class GenericMethodDemo {

	public static void main(String[] args) {
		String [] names = { "a", "b", "c", "d", "e" };
		Integer []  numbers = { 1, 2, 3, 4 };
//		showStringArray(names);
//		showIntegerArray(numbers);
		
		showArray(names);
		showArray(numbers);
	}
	
	<T> T test (T a , T b) {
		return b;
		
	}
	
	private static <E> void showArray(E[] arr) {
		for(E e : arr) {
			System.out.print(e + " ");
		}
		System.out.println();
	}

	private static void showIntegerArray(Integer[] numbers) {
		for(Integer i : numbers) {
			System.out.print(i + " ");
		}
		System.out.println();
	}

	private static void showStringArray(String[] names) {
		for(String s : names) {
			System.out.print(s + " ");
		}
		System.out.println();
	}

}
