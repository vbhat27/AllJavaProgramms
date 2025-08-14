//Write a program to count no of words in a given string using java.
public class StringCount {

	
	public static void main(String[] args) {
		
		String str = "Hello Welcome to Hubli City";
		String[] words = str.split(" ");
		int count=0;
		
		for(int i=0;i<words.length;i++)
		{
			
			count++;
			
		}
		System.out.println("Total number of strings available in a given string are = " +count);
		
		
		
		
		 String name = "PPRAPSHPNTP";
	       char[] ch = name.toCharArray();
	       int counts = 0;
	       
	       for(int i=0;i<ch.length;i++){
	           
	           for(int j=i+1;j<ch.length;j++){
	               
	               if(ch[i]==ch[j]){
	       
	                counts++;
	                
	               }	
	           }
		
		
	}
	       System.out.println(counts);
	}
	
}
