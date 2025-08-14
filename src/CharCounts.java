//Write a program to check the no.of occurrences of a given character within the given string without using any loop. 
//[Hint: String str=”How was your day today”; char c=’a’; no.of occurrences of a is=3]

public class CharCounts {

	public static void main(String[] args) {
	
		
		String original = "Hellohi";
		String str = original.toLowerCase();
		char c = 'a';
		
		long count = str.chars().filter(s->s==c).count();
		
		
		System.out.println("Total number of character th are available in the given string are = " +count);
		
		
		
		//Using for ASCII values
		
		
		int[] b = new int[256];
		char[] ch = original.toCharArray();
		
		
		for (char newch : original.toCharArray()) {
			 b[newch]++;
        }
		
		for(int i=0;i<b.length;i++) {
			
			if(b[i]>0) {
				
				
				System.out.println((char) i +" : " + b[i]);
				
			}
			
			
		}
		

		//Using loops
		String loopString = "hhellowppe";
				char[] charr = loopString.toCharArray();
				
				for(int i=0;i<=charr.length-1;i++) {
					
					for(int j =i+1;j<charr.length;j++) {
						
						if(charr[i]==charr[j]) {
							
							System.out.println("Repeatative characters are " + charr[i]);
							break;
						}
						
					}
				}
		
		
	}

}
