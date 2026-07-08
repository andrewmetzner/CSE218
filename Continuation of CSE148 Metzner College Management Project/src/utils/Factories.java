package utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import model.Name;

public class Factories {
	
	public static Name createName(String firstNameFile, String lastNameFile) {
		File fnFile = new File(firstNameFile);
		File lnFile = new File(lastNameFile);
		ArrayList<String> fnList = new ArrayList<>();
		ArrayList<String> lnList = new ArrayList<>();
		try (Scanner fnScanner = new Scanner (fnFile); Scanner lnScanner = new Scanner (lnFile);) {
			while (fnScanner.hasNextLine()) {
				fnList.add(fnScanner.nextLine());
			}
			
			while (lnScanner.hasNextLine()) {
				lnList.add(lnScanner.nextLine());
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
		String firstName = fnList.get((int) (Math.random() * fnList.size()));
		String lastName = lnList.get((int) (Math.random() * fnList.size()));
		return new Name(firstName, lastName);
		
	}
}
