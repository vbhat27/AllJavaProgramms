//how to find the largest of two numbers using ternary operator.
public class LargestOfTwo {

	public static void main(String[] args) {
		
		
		//Using ternary operands
		int num1 = 10;
		int num2 = 20;
	
		
		int res = (num1>num2) ? num1  : num2 ;
		
		System.out.println("Largest of 2 is = " + res);
		
		//Using if else
		
		if(num1>num2) {
			
			System.out.println("Largest is = " + num1);
		}
		else
			
			System.out.println("Largest is = " + num2);

	}

}
