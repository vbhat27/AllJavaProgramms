//Write a Java Program to reverse a string without using String inbuilt function.
public class Reverse_String {

	public static void main(String[] args) {
		
		String original ="Welcome";
		char[] ch = original.toCharArray();
		String reversed ="";
		
		//normal for loop
		for(int i=0;i<ch.length;i++)
		{
			
			reversed=ch[i]+reversed;
			
		}
		System.out.println(reversed);
		
		//Using reverse for loop
		for(int j=ch.length-1;j>=0;j--)
		{
			
			System.out.print(ch[j]);
			
			
			
		}
		System.out.println();
		//Using inbuilt functions
		String inbult = "Hello";
		StringBuffer buff = new StringBuffer(inbult);
		buff.reverse();
		
		System.out.println(buff);
		
		
		
	}

}
