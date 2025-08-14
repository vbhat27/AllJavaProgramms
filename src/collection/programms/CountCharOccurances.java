//Java program to print he occurrences of chars in a given string
package collection.programms;

import java.util.HashMap;
import java.util.Scanner;

public class CountCharOccurances {

	
	 static void charsCounting(String str){
	        
		 	//Converting the string str to character array
	        char[] c = str.toCharArray();
	        
	        //Creating a hashmap to store the characters
	        HashMap<Character,Integer> hm = new HashMap<>();
	        
	        //Using enhanced for loop
	        for(char chars : c){
	        	
	        	//Checking if the String contains any spaces then its NOT going to consider
	            if(!String.valueOf(chars).isBlank()){
	            	
	            //Checking if the hashmap already contains the key if not then else will execute 
	            
	            if(hm.containsKey(chars)){
	                
	            	//If in the given string the characters are repeated then using get(chars)+1 to get the counts
	                hm.put(chars,hm.get(chars)+1);
	            }
	            else{
	                
	            	//Else condition will execute if the map does not contain any dupes
	                hm.put(chars,1);
	            }
	        }
	       }
	      System.out.println("Counts of char " + str + "=" +hm);  
	        
	        
	    }
	public static void main(String[] args) {
	
		Scanner scan  = new Scanner(System.in);
		String str = scan.nextLine();
	    charsCounting(str);
		
		

	}

}
