package p1_stacks;

public class StackX {
	private long [] stackArr;
	private int top; // where I add and remove, push and pop data
	private int maxSize;
	
	public StackX(int maxSize) {
		stackArr = new long[maxSize];
		top = -1;
		this.maxSize = maxSize;
	}

	
	
	public long peek() { // top stay same place
		return stackArr[top];
	}
	
	public long pop() { // post decrement
		return stackArr[top--];
	}
	
	public void push(long value) {
		stackArr[++top] = value;
	}
	
//	public void push(long val) {
//		if(isFull()) {
//			System.out.println("The stack is full");
//		} else {
//			stackArr[++top] = val;
//		}
//	}
	
	public boolean isFull() {
		return top == maxSize - 1;
	}
	
	public boolean isEmpty() {
		return top == -1;
	}
	
}
