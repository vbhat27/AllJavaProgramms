package imp.programms;

import java.util.Scanner;

public class SubsequenceString {

	static void givenSubString(String str,String ans) {
		
		if(str.length()==0) {
			
			System.out.println(ans);
			return;
		}
		
		//When the char is picked
		givenSubString(str.substring(1),ans+str.charAt(0));
		
		//When the char is not picked
		givenSubString(str.substring(1),ans);
		
	}
	
	public static void main(String[] args) {
		
	Scanner scan = new Scanner(System.in);
	String str = scan.next();
	
	givenSubString(str,"");
	
	
		
	}

}
