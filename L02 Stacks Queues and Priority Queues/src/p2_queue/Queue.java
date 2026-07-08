package p2_queue;

public class Queue {
	private long[] qArr;
	private int front;
	private int rear;
	private int nItems;
	private int maxSize;
	
	public Queue(int maxSize) {
		this.maxSize = maxSize;
		qArr = new long[maxSize];
		front = 0;
		rear = -1;
		nItems = 0;
	}
	
	public void enqueue(long val) {
		if (rear == maxSize - 1) {// wrap around
			rear = -1;
		}
		qArr[++rear] = val;
		nItems++;
	}
	
	public long dequeue() {
		long temp = qArr[front++];
		if (front == maxSize) { front = 0; } 
		
		nItems --;
		
		return temp;
	}
	
	public long peekFront() {
		return qArr[front];
	}
	
	public int size() {
		return nItems;
	}
	
	public boolean isEmpty() {
		return nItems == 0;
	}
	
	public boolean isFull() {
		return nItems == maxSize;
	}
	
}
