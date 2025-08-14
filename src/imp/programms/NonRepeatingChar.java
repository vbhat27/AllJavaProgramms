//Java program to find the first non-repeating character in a string
//Example: "swiss" → 'w'
package imp.programms;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class NonRepeatingChar {

	static void normalWay() {
		
		String str = "swiss";
		
		char ch = 0;
		
		for(int i =0;i<str.length();i++) {
			
			
			for(int j=0;j<str.length();j++) {
				
				
				if(i!=j && str.charAt(i) != str.charAt(j)) {
					
					ch = str.charAt(j);
					break;
					
				}
				
			}
			
		}
		System.out.println(ch);	
		
	}
	
	static void hashMap() {
		
		Map<Character,Integer> hm = new HashMap<>();
		
		String str = "sswiss"; 
		
		char[] ch = str.toCharArray();
		
		for(char hmCheck : ch) {
			
			if(hm.containsKey(hmCheck)) {
				
				hm.put(hmCheck, hm.get(hmCheck)+1);
			}
			else {
				
				hm.put(hmCheck, 1);
			}
			
		}
		
		System.out.println(hm);
		
		for(Entry<Character,Integer> entrySet : hm.entrySet()) {
			
			if(entrySet.getValue()==1) {
				
				System.out.println(entrySet.getKey());
				break;
				
			}
			
		}
		
	}
	
	
	public static void main(String[] args) {
		
		normalWay();
		hashMap();
	}

}
