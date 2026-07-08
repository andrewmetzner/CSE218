package wb3_stack;

public class StackY {
	private int max;
	private char[] arr;
	private int top;
	
	public StackY(int max) {
		this.max = max;
		arr = new char[max];
		top = -1;
	}
	
	public void push(char j) {
		arr[++top] = j;
 	}
	
	public char pop() {
		return arr[top--];
	}
	
	public char peek() {
		return arr[top];
	}
	
	public boolean isEmpty() {
		return (top == -1) ;
	}
	
	public boolean isFull() {
		return top == max - 1 ;
	}
}
