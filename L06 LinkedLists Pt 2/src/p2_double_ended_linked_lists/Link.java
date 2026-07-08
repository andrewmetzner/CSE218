package p2_double_ended_linked_lists;

public class Link {
	public double dData;
	public Link next;
	
	public Link(double dData) {
		this.dData = dData;
	}
	
	public void displayLink() {
		System.out.print(dData + " ");
	}
}