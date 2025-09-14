package assign_1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class main {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		transposition_encryption te = new transposition_encryption();
		substitution_encryption se = new substitution_encryption();

		ab se1 = new substitution_encryption();
		ab te1 = new transposition_encryption();

		int input;
		int key = -1;
		String FB;
		List<Character> txt = new ArrayList<>();

		System.out.println("Please Choose an option");
		System.out.println("1- Encryption");
		System.out.println("2- Decryption");
		input = scan.nextInt();
		if (input == 1) {
			System.out.println("1- Transposition Encryption");
			System.out.println("2- Substitution Encryption");
			input = scan.nextInt();
			System.out.println("Enter the file path");
			FB = scan.next();
			while (key < 0 || key > 255) {
				System.out.println("The key must be between 0 & 255");
				System.out.println("Enter the key");
				key = scan.nextInt();
			}
			if (input == 1) {
				te1.readFile(FB);
				txt = te1.getFileContent();
				System.out.println(txt);
				te1.initialize(te1.readFile(FB), key);
				System.out.println(te1.encrypt());

			} else if (input == 2) {
				se1.readFile(FB);
				txt = se1.getFileContent();
				System.out.println(txt);
				se1.initialize(se1.readFile(FB), key);
				System.out.println(se1.encrypt());
			}

		}

		/*
		 * List<Character> chars = new ArrayList<>();
		 * 
		 * String strFileDirectoryPath = "d:/1.txt"; // Construct file object
		 * transposition_encryption t = new transposition_encryption();
		 * t.readFile(strFileDirectoryPath);
		 * 
		 * System.out.println(t.getFileContent());
		 * 
		 * transposition_encryption ms = new transposition_encryption("efghi", 2);
		 * System.out.println(ms.encrypt()); ms= new transposition_encryption("ghijk",
		 * 2); System.out.println(ms.decrypt());
		 * 
		 * substitution_encryption ns = new substitution_encryption("bee", 800);
		 * System.out.println(ns.encrypt());
		 * 
		 * ns = new substitution_encryption("nqq", 90);
		 * System.out.println(ns.decrypt());
		 */

		/*
		 * Scanner in=new Scanner(System.in);
		 * 
		 * System.out.print("Enter keyword: "); String key=in.nextLine();
		 * System.out.print("Enter message to encrypt: "); String msg=in.nextLine();
		 * 
		 * sad pfEncryption=new sad(); pfEncryption.makeArray(key);
		 * msg=pfEncryption.manageMessage(msg); pfEncryption.doPlayFair(msg, "Encrypt");
		 * String en=pfEncryption.getEncrypted();
		 * System.out.println("Encrypting....\n\nThe encrypted text is: " + en);
		 * System.out.println("=======================================");
		 * pfEncryption.doPlayFair(en, "Decrypt");
		 * System.out.print("\nDecrypting....\n\nThe encrypted text is: " +
		 * pfEncryption.getDecrypted());
		 */

	}

}
