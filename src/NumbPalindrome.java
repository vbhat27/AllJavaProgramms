//Write a Java Program to find whether a number is palindrome or not.
public class NumbPalindrome {

	public static void main(String[] args) {
		
		int num = 111;
		int sum =0;
		int r;
		int temp=num;
		
		while(num>0) {
			
				r = num%10; //111%10=1				//11%10=1			//1%10=1
				sum=(sum*10)+r; //0*10+1=1		    //1*10+1=11		    //11*10+1=111
				num=num/10; //111/10=11				//11/10=1			//1/10=0
			
		}
		if(temp==sum) {
			
			
			System.out.println("Given number is a palindrome");
			
		}
		else {
			System.out.println("Given number is NOT a palindrome");
		}
		
	}

}
