package wb3_stack;

public class Reverser {
	private String input ;
	private String output ;
	
	public Reverser(String input) {
		this.input = input;
	}
	
	public String doReverse() {
		int stackSize = input.length();
		StackY theStack = new StackY(stackSize);
		
		for (int j = 0; j < input.length(); j++) {
			char cha = input.charAt(j);
			theStack.push(cha);
		}
		output = "";
		while ( !theStack.isEmpty() ) {
			char cha = theStack.pop();
			output = output + cha;
		}
		return output;
	}
}
