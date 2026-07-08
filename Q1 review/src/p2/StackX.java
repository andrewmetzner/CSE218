package p2;

public class StackX {
	private int [] arr;
	private int top;
	private int max;
	
	public StackX(int max) {
		arr = new int[max];
		top = -1;
		this.max = max;
	}
	
	public long peek() { 
		return arr[top];
	}
	
	public long pop() { 
		return arr[top--];
	}
	
	public void push(int value) {
		arr[++top] = value;
	}
	
	public boolean isEmpty() {
		return top == -1;
	}
	
	public int findArrSize() {
		return arr.length - 1;
	}
	
}
