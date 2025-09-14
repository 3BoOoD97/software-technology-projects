package assign_1;

import java.util.ArrayList;
import java.util.List;

public class transposition_encryption extends ab{

	private String decryptplainTxt="";
	 
	private String encryptplainTxt="";
	private List<Character> message= getFileContent();
	
	private String plainTxt;
	private	int key;
	
	public transposition_encryption() {
		key=0;
		plainTxt="";
	}
	

	public void initialize(String str, int num) {
		this.plainTxt = plainTxt;
		this.key = key;
	}

	public String encrypt() {
		for(int i=0;i<plainTxt.length();i++) {
		char chr= this.plainTxt.charAt(i);
		encryptplainTxt=encryptplainTxt+ (char)(chr+this.key);
		}
		return encryptplainTxt;
		
	}
	
	public String decrypt() {
		String n ="";
		for(int i=0;i<plainTxt.length();i++) {
			char chr= this.plainTxt.charAt(i);
			n=n+ (char)(chr-this.key);
			}
			return n;
	}
	
	

}
