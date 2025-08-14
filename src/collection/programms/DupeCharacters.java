package collection.programms;

import java.util.HashMap;
import java.util.Set;

public class DupeCharacters {
	
static void stringReverse(String str){
	
        
        char[] ch = str.toLowerCase().toCharArray();
        
        HashMap<Character,Integer> hm = new HashMap<>();
        
        for(Character c : ch){
            
            if(!hm.containsKey(c)){
                
              hm.put(c,1);
                
            }
        } 
        
        Set<Character> s = hm.keySet();
        
        for(Character c : s){
            
                 System.out.print(c);
            
        }
        
    }

	public static void main(String[] args) {
		
		 String str = "VeeNAaaa";
	        
	     stringReverse(str);
		
	}

}
