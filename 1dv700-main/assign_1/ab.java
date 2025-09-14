package assign_1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class ab {

	private List<Character> chars = new ArrayList<>();
	Scanner scan = new Scanner(System.in);

	public String readFile(String FDB) {
		String scannedline = "";
		File file = new File(FDB);
		try {
			Scanner scan = new Scanner(file);
			while (scan.hasNextLine()) {
				 scannedline = scan.nextLine();

				for (char ch : scannedline.toCharArray()) {
					chars.add(ch);
				}
			}
			scan.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return scannedline;
	}

	public List<Character> getFileContent() {
		return chars;
	}

	/*
	public Object options() {
		int input;
		int key;
		String FB;
		System.out.println("Please Choose an option");
		System.out.println("1- Encryption");
		System.out.println("2- Decryption");
		 input = scan.nextInt();
		if (input==1) {
			System.out.println("1- Transposition Encryption");
			System.out.println("2- Substitution Encryption");
			
				System.out.println("Enter the file path");
				FB= scan.next();
				System.out.println("Enter the key");
				key=scan.nextInt();
				  if(key<0 || key >255){
			            System.err.println("The key must be between 0 & 255");
			            return options();
				  }
				   if(input==1) { 
					   

			}
			else if(input==2) {
			
				  }
				
			}
			else 
				return options();
		}
		else if (input==2) {
			
		}
		else 
		return options();
		return input;
	}
	*/

	public abstract String encrypt();

	public abstract String decrypt();
	public abstract void initialize(String plainTxt, int key);

}
