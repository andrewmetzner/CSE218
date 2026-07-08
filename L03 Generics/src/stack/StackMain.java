package stack;

public class StackMain {

	public static void main(String[] args) {
		StackX<Double> stack = new StackX<>(Double.class, 10);
		stack.push(10.10);
		stack.push(20.0);
		stack.push(30.0);
		stack.push(40.0);
		
		while(!stack.isEmpty()) {
			System.out.println(stack.pop());
		}

	
	}

}
