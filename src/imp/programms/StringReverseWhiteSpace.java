package imp.programms;

public class StringReverseWhiteSpace {

	public static void main(String[] args) {
		
		String str = "Veena Bhat Wipro";
		
		//char[] ch = 0;
		
		String newCh = "";
		
		for(int i=str.length()-1;i>=0;i--) {
			
			newCh = newCh+str.charAt(i);
			
			
		}
		System.out.println(newCh);
		
		
	}

}
