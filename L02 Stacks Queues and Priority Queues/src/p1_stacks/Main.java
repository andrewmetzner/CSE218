package p1_stacks;

public class Main {

	public static void main(String[] args) {
		StackX stack = new StackX(10);
		stack.push(10);
		stack.push(20);
		stack.push(30);
		stack.push(40);
//		System.out.println("Peek: " + stack.peek());
//		System.out.println("Pop value: " + stack.pop());
//		System.out.println("Pop value: " + stack.pop());
//		
		
		while(!stack.isEmpty()) {
			System.out.println(stack.pop());
		}

	
	}

}
