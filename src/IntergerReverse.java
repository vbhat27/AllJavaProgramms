
public class IntergerReverse {

	public static void main(String[] args) {
		
		//Method1: Using algorithm
		long beforeRev = 1112;
		long temp = beforeRev;
		long rev =0;
		
		while(beforeRev!=0) {
		
			rev = rev * 10 + beforeRev%10;
			
			beforeRev = beforeRev/10;
			
	    }
		System.out.println("Reverse of given integer is " + rev);
		if(rev==temp) {
			
			System.out.println("Given number " +rev+ "is a palindrome");
		}
		else {
			System.out.println("Given number " +rev+ " is NOT a palindrome");
			
		}
		

		//Using String Buffer
		
		long num = 456789;
		System.out.println(new StringBuffer(String.valueOf(num)).reverse());
  }
}
