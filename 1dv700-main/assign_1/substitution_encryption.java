package assign_1;

import java.util.List;

public class substitution_encryption extends ab {

	/* private List<Character> message = getFileContent(); */
	private String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

	private String output = null;
	private char[] letter = alpha.toCharArray();
	private char[] input = null;
	private int res = 0;

	private String encryptMsg = "";
	private String decryptMsg = "";
	private String plainTxt;
	private int key;

	public substitution_encryption() {
		key = 0;
		plainTxt = "";
	}

	public void initialize(String plainTxt, int key) {
		this.plainTxt = plainTxt;
		this.key = key;
	}

	public String encrypt() {
		input = plainTxt.toUpperCase().toCharArray();
		for (int k = 0; k < input.length; k++) {
			for (int i = 0; i < letter.length; i++) {
				if (input[k] == letter[i]) {
					input[k] = letter[(i + key) % letter.length];
					break;
				}
			}
		}
		output = new String(input);
		return output;
	}

	public String decrypt() {
		input = plainTxt.toUpperCase().toCharArray();
		for (int k = 0; k < input.length; k++) {
			for (int i = 0; i < letter.length; i++) {
				if (input[k] == letter[i]) {
					res = (i - key);
					while (res < 0)
						res = res + letter.length;
					input[k] = letter[res % letter.length];
					break;
				}
			}
		}
		output = new String(input);
		return output;
	}

	/*
	 * public String encrypt() { for(int i=0;i<msg.length();i++) { char chr=
	 * this.msg.charAt(i); encryptMsg=encryptMsg+ (char)(chr+this.key); } return
	 * encryptMsg;
	 * 
	 * }
	 * 
	 * public String decrypt() { String n =""; for(int
	 * i=0;i<encryptMsg.length();i++) { char chr= this.encryptMsg.charAt(i); n=n+
	 * (char)(chr-this.key); } return n; }
	 */
}