package hanoi;

public class Hanoi {
	private int numDiscs;
	private int count = 0;
	
	public Hanoi(int numDiscs) {
		this.numDiscs = numDiscs;
		moveDiscs(numDiscs, 1, 2, 3);
	}
	
	private void moveDiscs(int numDiscs, int peg1, int peg3, int peg2) {
		if (numDiscs > 0) {
			moveDiscs(numDiscs - 1, peg1, peg2, peg3);
			count++;
			moveDiscs(numDiscs - 1, peg2, peg1, peg3);
		}
	}
	
	public int getCount() { return count; }
}
