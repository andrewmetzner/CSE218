package p1_simple_linked_lists;

public class Link <T,Q>{
	public T iData;
	public Q dData;
	public Link next;
	
	public Link(T id, Q dd) {
		iData = id;
		dData = dd;
	}
	
	public void displayLink() {
		System.out.print(this.toString() + " ");
	}

	@Override
	public String toString() {
		return "[" + iData + ", " + dData + "]";
	}
}
