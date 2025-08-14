//Write a program to sort the characters of given string using java.
//ex: "hello"  o/p-> ehllo

import java.util.Arrays;

public class StringSort {

	public static void main(String[] args) {
		
		String str = "hello";
		System.out.println("Original string is : " +str);
		String ch =charsorting(str);
		System.out.println("Sorted characters in the given array are " + ch);
		

	}
 
	public static String charsorting(String sort)
	{
		
		char[] ch = sort.toCharArray();
		Arrays.sort(ch);
		return new String(ch);
	}
}
