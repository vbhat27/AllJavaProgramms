//Java program to Check Two Strings are Anagram Or Not using Sort and Equals in Java

package imp.programms;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram1 {

	static boolean anagramCheck(String str1,String str2) {
		
		//Algorithm:
		//Take 2 strings str1 and str2
		//Remove the while space by using replace method. \\s is considered as empty space.
		//Check if the length of the strings do not match then return false
		//If the length matches then convert the string to lowercase and then convert in into a character array
		//Sort both the arrays
		//check if both the arrays matched then return the value
		
		
		
		String s1 = str1.replace("\\s","");
		String s2 = str2.replace("\\s","");
		
		if(s1.length()!=s2.length()) {
			
			return false;
		}
		else {
			
			char[] c1 = s1.toLowerCase().toCharArray();

			char[] c2 = s2.toLowerCase().toCharArray();
			
			Arrays.sort(c1);
			Arrays.sort(c2);
			
			return Arrays.equals(c1, c2);
		}
		
	}
	
	public static void main(String[] args) {
		
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter string 1");
		String str1 = scan.next();
		
		System.out.println("Enter string 2");
		String str2 = scan.next();
		
		
		boolean value = anagramCheck(str1,str2);
		
		System.out.println("Result is  = " + value);

	}

}
