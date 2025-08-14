package imp.programms;

public class InterchangeChars {

	public static void main(String[] args) {
		
		String str1 = "automation";
		
		char temp = 0;
		
		char[] ch = str1.toCharArray();
		
		
		for(int i = 0;i<ch.length;i = i+2) {
			
				temp = ch[i]; 
				ch[i]  = ch[i+1];
				ch[i+1] = temp;
				
		
			}
		

		String str2 = new String(ch);
		System.out.print(str2);
		
	}

}
