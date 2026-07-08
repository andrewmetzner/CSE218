package wb3_queue;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class App {

	public static void main(String[] args) throws IOException {
		String input, output;
		
		while(true) {
			System.out.println("===================================================");
			System.out.println("Enter a string [RET to terminate program]: ");
			System.out.flush();
			input = getString();
			if ( input.equals("") ) {
				System.out.println("===================================================");
				System.out.println("Terminating program... \nGoodbye!");
				System.out.println("===================================================");
				break;
			}
			
			Reverser reverse = new Reverser(input);
			output = reverse.doReverse();
			System.out.println("\nReversed: " + output);
		}
	}

	private static String getString() throws IOException {
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader bufferReader = new BufferedReader(isr);
		String s = bufferReader.readLine();
		
		return s;
	}

}
