package p3_double_ended;

import java.util.Optional;

public class LinkList {
	private Link first;
	private Link last;
	
	public boolean isEmpty() {
		return first == null;
	}
	
	public Link deleteFirst() {
		Link temp = first;
		if(first.next == null) { // first is the only link
			last = null;
		}
		first = first.next;
		return temp;
	}
	
	public Optional<Link> deleteLast() {
//		return Optional.ofNullable(new Link(50, 50.3));
		return Optional.ofNullable(null);

	}
	
	public void display() {
		Link current = first;
		while(current != null) {
			current.display();
			current = current.next;
		}
		System.out.println();
	}
	
	public void insertLast(int iData, double dData) {
		Link newLink = new Link(iData, dData);
		if(isEmpty()) {
			first = newLink;
			last = newLink;
		} else {
			last.next = newLink;
			last = newLink;
		}
	}
	
	public void insertFirst(int iData, double dData) {
		Link newLink = new Link(iData, dData);
		if(isEmpty()) {
			first = newLink;
			last = newLink;
		} else {
			newLink.next = first;
			first = newLink;
		}
	}
}