package p1_simple_linked_lists;

public class LinkList<T,Q> {
	private Link first;
	
	public void LinkList() {
		first = null;
	}
	
	public boolean isEmpty() {
		return first == null;
	}
	
	public void insertFirst(T id , Q dd) {
		Link newLink = new Link(id, dd);
		newLink.next = first;
		first = newLink;
	}
	
	public Link deleteFirst() {
		Link temp = first;
		first = first.next;
		return temp;
	}
	
	public void displayList() {
//		System.out.print("List (first-->last): ");
		Link current = first;
		while (current != null) {
			current.displayLink();
			current = current.next;
		}
		System.out.println("");
	}
	
	// Linklist2
	
	public Link find(T key)	{
		Link current = first;
		while(current.iData != key) {
			if(current.next == null)
				return null;
			else
				current = current.next;
		}
	return current;
	}

	public Link delete(T key) {
		Link current = first;
		Link previous = first;
		while(current.iData != key)	{
			if(current.next == null) {
				return null;
			} else {
				previous = current;
				current  = current.next;
			}
		}
		if (current == first) {
			first = first.next;
		} else {
			previous.next = current.next;
		}
		return current;
	}
	
}
