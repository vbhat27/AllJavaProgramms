//Write a program to print even length word in a given string using java.
//ex: "hai welcome to the java program"   o/p-> to-2    java->4
public class EvenLengthString {

	public static void main(String[] args) {
	
		String str = "hai welcome to the java program";
		
		String[] arry = str.split(" ");
		System.out.println("Even number of strings available in the given string is : ");
		for(String a:arry)
		{
			
			if(a.length()%2==0)
			{
				
				System.out.println(a);
				
			}
			
		} 
		
	}
}
