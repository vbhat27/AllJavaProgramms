package collection.programms;

import java.util.HashMap;

public class StringCount {

	 static void stringCount(String str){
	        
	       String[] given = str.split(" ");
	        
	        HashMap<String,Integer> hm = new HashMap<>();
	        
	        for(String s : given){
	            
	            if(hm.containsKey(s)){
	                
	                hm.put(s, hm.get(s)+1);
	                
	            }
	            else{
	                
	                hm.put(s,1);
	            }
	        }
	        
	         System.out.println(hm);
	        
	    }
	
	public static void main(String[] args) {
		
		String str = "this This is vishnu priya from hyderabad is is hyd";
        
	    stringCount(str);

	}

}
