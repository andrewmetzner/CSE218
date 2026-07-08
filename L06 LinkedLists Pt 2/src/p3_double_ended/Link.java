package p3_double_ended;

public class Link {
	public int iData;
	public double dData;
	public Link next;

	public Link(int iData, double dData) {
		this.iData = iData;
		this.dData = dData;
	}

	@Override
	public String toString() {
		return "Link [iData=" + iData + ", dData=" + dData + "]";
	}

	public void display() {
		System.out.println(this);
	}

}