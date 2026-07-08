package wb3_queue;

public class QueueMachine {
	private int maxSize;
    private char[] queArray;
    private int front;
    private int rear;
    private int nItems;

    public QueueMachine(int s) {
        maxSize = s;
        queArray = new char[maxSize];
        front = 0;
        rear = -1;
        nItems = 0;
    }

    public void insert(char j) {
        if (rear == maxSize - 1) { // Wrap around
            rear = -1;
        }
        queArray[++rear] = j;
        nItems++;
    }

    public char remove() {
        char temp = queArray[front++];
        if (front == maxSize) { // Wrap around
            front = 0;
        }
        nItems--;
        return temp;
    }

    public boolean isEmpty() {
        return (nItems == 0);
    }

    public boolean isFull() {
        return (nItems == maxSize);
    }
}
