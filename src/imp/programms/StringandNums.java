package imp.programms;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Map.Entry;

public class StringandNums {
	
	static String appendNums(String str) {
		
		//Algorithm
		//Take a empty String ans to store the characters
		//Take a character to store the 0th position of str
	    //Take a integer count to increment if dupes found
		//Using for loop iterate till length of string str
		//Put an if condition and check that if character stored in zero'th position is equals to str(i)th position
		//If yes then increment count by 1
		//In else condition add the value of character in ans string 
		//Add ans string with count variable
		//Start the count from 1
		//Change the value in ch variable as str.charAt(i)
		//return ans variable
	 
		
		String ans ="";
		int count =0;
		char ch = str.charAt(0);
		
		for(int i=0;i<str.length();i++) {
		
			if(str.charAt(i)==ch) {
				
				count++;
			}
			else {
				
				ans+=ch;
				
				if(count>1) {
				ans+=count;
				
				count =1;
				}
				ch=str.charAt(i);
			}
			if(i==str.length()-1) {
			
				ans+=ch;
				
				if(count>1) {
				ans+=count;
				
				count =1;
				}
				
			}
			
		}
		return ans;
	}
	
	

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		String str = scan.next();
		
		System.out.println(appendNums(str));
				
	}

}
