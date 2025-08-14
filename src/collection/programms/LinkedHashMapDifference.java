//Linked HasMap maintains the insertion order where as Hash Map do not maintain insertion order

package collection.programms;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class LinkedHashMapDifference {

	public static void main(String[] args) {
		
		LinkedHashMap <String,Integer> lhm = new LinkedHashMap<>();
		
		lhm.put("Google",1 );
		lhm.put("TCS",2 );
		lhm.put("Wipro", 3);
		lhm.put("HCL",4 );
		lhm.put("Paytm", 5);
		lhm.put("PhonePay", 6);
		
		Iterator it = lhm.entrySet().iterator();
		
		while(it.hasNext()) {
			
			Map.Entry pairs = (Map.Entry) it.next();
			
			System.out.println(pairs);
			
			
			
		}
		
		
	}

}
