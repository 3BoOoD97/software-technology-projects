package assign_1;

import java.util.Scanner;
import assign_1.transposition_encryption;
public class sad {
	Scanner scan = new Scanner(System.in);

	public Object options() {
		  transposition_encryption ms = new transposition_encryption();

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
			if(input==1) {
				System.out.println("Enter the file path");
				FB= scan.next();
				System.out.println("Enter the key");
				key=scan.nextInt();
				  if(key<0 || key >255){
			            System.err.println("The key must be between 0 & 255");
			            return options();
				  }
				  else 
					   ms = new transposition_encryption();

			}
			else if(input==2) {
				System.out.println("Enter the file path");
				FB= scan.next();
				System.out.println("Enter the key");
				key=scan.nextInt();
				  if(key<0 || key >255){
			            System.err.println("The key must be between 0 & 255");
			            return options();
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



	}
