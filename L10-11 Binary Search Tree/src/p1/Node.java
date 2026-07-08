package p1;

public class Node { // all field public so we do not need getter/setter
	public int iData; // key
	public double dData;
	public Node leftChild;
	public Node rightChild;
	
	public void displayNode() {
//		System.out.print(iData + ", " + dData);
		System.out.print(iData);
		System.out.print(", ");
		System.out.println(dData);
	}
	
}
