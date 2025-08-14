//Write a program to check string is palindrome or not.
public class StringPalindrome {

	public static void main(String[] args) {
	

		String str = "ADDA";
		char[] ch = str.toCharArray();
		String palindrome ="";
		
		for(int i=0;i<ch.length;i++) {
			
			palindrome = ch[i]+palindrome;
			
		}

		if(palindrome.equalsIgnoreCase(str))
		{
			System.out.println("Given string is a palindrome");
		}
		else {
			System.out.println("Given string is NOT a palindrome");
			
		}
		
	}
		
}
