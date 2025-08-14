//Program to find the letter starting with letter 'A' using for loop and collection frame work

import java.util.ArrayList;

public class StringStart {

	public static void main(String[] args) {
		
		StringStart str = new StringStart();
		str.usingloop();
		str.streamsAPI();
		
		
	}
		public void usingloop() {
		ArrayList<String> arr = new ArrayList<>();
		arr.add("Ajay");
		arr.add("Ananya");
		arr.add("Sanket");
		arr.add("Sahana");
		arr.add("Aradhya");
		int count =0;
		
		for(int i=0;i<arr.size();i++) {
			
			String actual = arr.get(i);
			if(actual.startsWith("A")) {
				
				count++;
			}
		
			
		}
		System.out.println("Number of names starting letter A is = " +count);  
		
		
		}	
		
		public void streamsAPI() {
		//Program to find the letter starting with letter 'A' using for streams API
		ArrayList<String> arr = new ArrayList<>();
		arr.add("Ajay");
		arr.add("Ananya");
		arr.add("Sanket");
		arr.add("Sahana");
		arr.add("Aradhya");
		//int count =0;
		
		
		
		long count = arr.stream().filter(s->s.contains("A")).count();	
		
		System.out.println("Number of names starting letter A is = " +count);
		
	}  

	
	
}

	
	
	
	




