//Write a Java Program to count the number of words in a string using HashMap.
import java.util.HashMap;
import java.util.Map;

public class HashMapExample {

	public static void main(String[] args) {
	
		Map<String,Integer> hash = new HashMap<>();
		String str ="Helo Hi Hi Welcome";
		String[] split = str.split(" ");
		
	
		for(int i=0;i<split.length;i++)
		{
			if(hash.containsKey(split[i]))
			{
				int count =hash.get(split[i]);
			 hash.put(split[i], count+1);
			}
			else
			{
				hash.put(split[i], 1);
			}
		}
		
		System.out.println(hash);
	}

}
