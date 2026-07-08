package wb3_stack;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class App {

	public static void main(String[] args) throws IOException {
		String input, output;
		
		while(true) {
			System.out.println("===================================================");
			System.out.println("Enter a string (hit enter to terminate program): ");
			System.out.flush();
			input = getString();
			if ( input.equals("") ) {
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
