
public class LongestPalindrome {

	public static void main(String[] args) {
		
		String str = "ABBA DABBA SAAS SAKKA";
		String[] strArr = str.split(" ");
		
		String newArr = null;
		
		
		for(int i=strArr.length-1;i>0;i--) {
			
		for(int j=strArr.length-i;j>0;j--) {
			
			newArr=strArr[i]+newArr;
			
			
		}
		if(strArr[i].equalsIgnoreCase(newArr)) {
			
			System.out.println("This string is palindrome : " + strArr[i]);
		}
		else {
			
			System.out.println("This string is NOT a palindrome : " + strArr[i]);
		}
		

			
			
		}
		
		

	}

}
