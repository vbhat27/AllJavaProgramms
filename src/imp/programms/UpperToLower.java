//Write a Java program to convert uppercase to lowercase and vice versa
//(𝗘𝘅𝗮𝗺𝗽𝗹𝗲: HexAwarE → hEXaWARe)
package imp.programms;

import java.util.Scanner;

public class UpperToLower {

	static StringBuffer caseCheck(StringBuffer str) {
		
		int len = str.length();
		
		
		for(int i = 0;i<len;i++) {
			
			Character ch = str.charAt(i);
			
			if(Character.isLowerCase(ch)) {
				
				str.setCharAt(i, Character.toUpperCase(ch));
			}
			else if(Character.isUpperCase(ch)) {
				
				
				str.setCharAt(i, Character.toLowerCase(ch));
				
			}
		}
		return str;
		
	}
	
	
	public static void main(String[] args) {
		
	
		String str = "HexAwarE";
		
		StringBuffer build = new StringBuffer(str);
		
		
		System.out.println(caseCheck(build));
		
		

	}

}
