package p1_simpleLinkedLists;

public class SinglyLinkedList <T>{
	public Node<T> head;
	public Node<T> tail;
	public int size;
	
	public SinglyLinkedList() {
		head = null;
		tail = null;
		size = 0;
	}
	
	public Node<T> removeFirst() {
		Node <T> temp = head;
		if(head == tail) {
			tail = null;
			head = null;
		} else {
			head = head.next;
		}
		size --;
		return temp;
	}
	
	public boolean contains(T data) {
		Node<T> current = head;
		while(current != null) {
			if (current.data.equals(data)) {
				return true;
			}
			current = current.next;
		}
		return false;
	}
	
	public int size() {
		return size;
	}
	
	public boolean isEmpty() {
		return size == 0;
	}
	
	public void addFirst(T data) {
		Node<T> newNode = new Node<>(data);
		newNode.next = head;
		head = newNode;
		if (tail == null) {
			tail = newNode;
		}
		size++;
	}
	
	public void addLast (T data) {
		Node<T> newNode = new Node<>(data);
		if (head == null) {
			head = newNode;
			tail = newNode;
		} else {
			tail.next = newNode;
			tail = newNode;
		}
		size ++;
	}
	
}
