//Reverse String without changing positions of Spl Char in Java
public class AlphaNumStringRev {

	public static void main(String[] args) {
		
		String str = "t*s&c#";
		
		System.out.println("Original Array : " +str);
		
		int len = str.length();		//length=7
		
		char[] ch =  new char[len];   //storing the length of the string in an char array
		
		int j = len-1;				//j=7-1=6	
		
		
		for(int i=0;i<j;) {
			
			if(!Character.isAlphabetic(str.charAt(i))) {
				
				ch[i]=str.charAt(i);
				i++;
				
			}
			else if(!Character.isAlphabetic(str.charAt(j))) {
				
				ch[j]=str.charAt(j);
				j--;
			}
			else {
				
				ch[i]=str.charAt(j);
				ch[j]=str.charAt(i);
				i++;
				j--;
			}
			
			
		}
		
		System.out.println("Reverced Array : " + new String(ch));

	}

}
