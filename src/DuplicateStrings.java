//Write a program to find duplicate elements in an array.

import java.util.HashSet;

public class DuplicateStrings {

	public static void main(String[] args) {

		dupeCheck();
	}
	
	public static void dupeCheck()
	{
		
		String str = "Hello Welcome and Hello Have a Seat Seat Hello";
		String[] splitted = str.split(" ");
		int count=0;
		
		HashSet<String> set = new HashSet<String>();
		
		
		for(int i=0;i<splitted.length;i++)
		{
			
			for(int j=i+1;j<splitted.length;j++)
			{
				
				if(splitted[i].equalsIgnoreCase(splitted[j]))
				{
					count++;
					if(!set.contains(splitted[i]))
					{
						System.out.println("Duplicate elements " + splitted[i]);
						set.add(splitted[i]);
					}
					
					
				}
				
			
			}
	
		}

	}
}
