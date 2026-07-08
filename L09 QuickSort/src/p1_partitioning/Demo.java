package p1_partitioning;

public class Demo {

	public static void main(String[] args) {
		ArrayPar arr = new ArrayPar(100);
		arr.insert(3);
		arr.insert(5);
		arr.insert(9);
		arr.insert(4);
		arr.insert(20);
		arr.insert(8);
		arr.insert(10);
		arr.insert(7);
		arr.insert(6);
		arr.display();
		int partition = arr.partitionIt(0, arr.size() - 1, 5);
		System.out.println("the partition is at: " + partition);
		arr.display();
	}

}
