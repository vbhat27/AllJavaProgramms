package imp.programms;

import java.util.Scanner;

public class Anagram2 {

	static boolean anagramCheck(String str1, String str2) {
		
		     //Algorithm:
//Take 2 strings str1 and str2 to check anagram
//Remove the empty spaces from both the strings
//Take boolean flag with initial value as true
//Using if condition check if both the string length is 1 then return true
//Using a if condition check if both the string length is equal or not
//In else condition put the anagram solution
//Convert str1 to character array
//Take a StringBuilder Class and put str2 into it
//Using enhanced for loop  iterate through each character
//put the index of string builder character array into integer value
//Using if condition check if the integer value is less than -1 -->If yes then delete a single character present in string builder
//in else section set the flag to false and break out of the loop
		
		String s1= str1.replace("\\s", "");
		String s2= str2.replace("\\s", "");

		boolean flag = true;
		
		if(s1.length()==1 && s2.length()==1) {
			
			if(s1.equals(s2)) {
			return flag;
			
			}
			else {
				
				return false;
			}
		}
		
		if(s1.length()!=s2.length()) {
			
			return false;
			
		}
		else {
			
			char[] ch = s1.toCharArray();
			
			StringBuilder sb = new StringBuilder(s2);
			
			
			for(char c : ch) {
				
				int index = sb.indexOf("" + c);
				
				if(index != -1) {
					
					sb.deleteCharAt(index);
					
				}
				else {
					
					
					flag = false;
					break;
					
				}
			
			}	
			
		}
		return flag; 
		
	}
	
	
	public static void main(String[] args) {
		
		Scanner scan  = new Scanner(System.in);
		
		System.out.println("Enter string 1");
		String str1 = scan.next();
		
		System.out.println("Enter string 2");
		String str2 = scan.next();
		
		boolean flag = anagramCheck(str1,str2);
		
		System.out.println("If the given string is anagram ? " + flag);
		
		

	}

}
