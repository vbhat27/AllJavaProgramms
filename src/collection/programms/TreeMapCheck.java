//What is TreeMap?
//Tree Map is a class which extends Sorted Map
//It maintains the output the providing the key values in ascending order
//It also works with key and value pairs and uses put and get methods
//Allows one null key and multiple null values and duplicate values
//Not thread safe


package collection.programms;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapCheck {

	public static void main(String[] args) {
		
		
		TreeMap<String,Integer> tm = new TreeMap<>();
		
		tm.put("James", 100);
		tm.put("Brad",200 );
		tm.put("Albert", 400 );
		tm.put("George",50 ); 
		tm.put("Larry",900 );
		tm.put("Ted",120 );
		tm.put("Paul",300 );
		
		//Using for each
		tm.forEach((k,v)->System.out.println("key :" + k + "    values  :" + v));
		
		
		System.out.println("================================================");
		
		//Using iterator
		
		Iterator it  = tm.entrySet().iterator();
		
		while(it.hasNext()) {
			
			Map.Entry ent = (Map.Entry) it.next();
			
			System.out.println(ent);
				
		}
	
		
	}

}
