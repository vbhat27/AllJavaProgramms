//How to convert HashMap to ArrayList in Java? 
package collection.programms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HashMapToArrLi {

	public static void main(String[] args) {
		
		
		Map<String,Integer> hm = new HashMap<String,Integer>();
		
		hm.put("Wipro",1 );
		hm.put("Google",2 );
		hm.put("JP Morgan",3 );
		hm.put("TCS",4 );
		hm.put("Amazon", 5);
		
		
		//Iterating through map using iterator
		
		Iterator it = hm.entrySet().iterator();
		
		while(it.hasNext()) {
			
			
			Map.Entry pairs = (Map.Entry)it.next();
			
			System.out.println(pairs.getKey() + " = " + pairs.getValue());
			
			
		}
		
		System.out.println("==========================================================");
		
		
		//Converting above hashmap into arraylist
		//Getting the key set using hm.keySet()
		ArrayList<String> al = new ArrayList<String>(hm.keySet());
		
		System.out.println("Keys from hashmap : " );
		
		for(String l1 : al) {
		
			System.out.println(l1);
		}
		
		System.out.println("==========================================================");
		

		//Getting the values set using hm Value()
		ArrayList<Integer> al2 = new ArrayList<Integer>(hm.values());
		
		System.out.println("Values from hashmap : " );
		
		for(Integer l2 :al2) {
		

			System.out.println(l2);
			
			
		}

	}

}
