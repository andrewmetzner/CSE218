package p1;

public class Hanoi {
	private int numDiscs;
	private static int count = 0;
	
	public Hanoi(int numDiscs) {
		this.numDiscs = numDiscs;
		moveDiscs(numDiscs, 1, 3, 2);
	}
	
	public void moveDiscs(int numDiscs, int fromPeg, int toPeg, int tempPeg) {
		if (numDiscs > 0) {
			moveDiscs(numDiscs - 1, fromPeg, tempPeg, toPeg);
			System.out.println("Move a disc from peg " + fromPeg + " to peg " + toPeg);
			count++;
			moveDiscs(numDiscs - 1, tempPeg, toPeg, fromPeg);
		}
	}
	
	public static void main(String[] args) {
		Hanoi towerOfHanoi = new Hanoi(5);
		System.out.println(count);
	}

}
