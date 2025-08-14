//Write a Java Program to iterate HashMap using While and advance for loop.
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HashMapExample2 {

	public static void main(String[] args) {
		
		
		Map<String,Integer> hash = new HashMap<>();
		
		hash.put("Veena", 1);
		hash.put("Prashant", 2);
		hash.put("Raksha", 3);
		hash.put("Bhavana", 4);
		
		for(String name:hash.keySet())
		{
			
			System.out.println(name + hash.get(name));
		}
		
		Iterator it=hash.entrySet().iterator();
		while(it.hasNext())
		{
			
			Map.Entry me = (Map.Entry) it.next();
			System.out.println(me);
			
		}
		
		

	}

}
