package stack;

import java.lang.reflect.Array;

public class StackX <E>{
	private E[] stackArr;
	private int top;
	private int maxSize;
	
	public StackX(Class<E> clazz, int maxSize) {
//		stackArr = (E[])new Object[maxSize]; // cheap way , potential problem , cast error
		stackArr = (E[]) Array.newInstance(clazz, maxSize);
		top = -1;
		this.maxSize = maxSize;
	}

	public E peek() { 
		return stackArr[top];
	}
	
	public E pop() {
		return stackArr[top--];
	}
	
	public void push(E value) {
		stackArr[++top] = value;
	}

	public boolean isFull() {
		return top == maxSize - 1;
	}
	
	public boolean isEmpty() {
		return top == -1;
	}
	
}
