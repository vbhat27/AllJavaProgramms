//Write a program to check number is prime or not.

import java.util.Scanner;

public class PrimeCheck {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to check prime or not");
		int num = sc.nextInt();
		
		if(primeFunctionality(num)) {
		System.out.println("Given number is not prime = " +num);
		}
		else {
			System.out.println("Given number is NOT a prime number" + num);
		}
		
		
	}
	public static boolean primeFunctionality(int num)
	{
		
		if(num<0)
		{
			
			return false;
		}
		else{
			
			if((num%2==0) ) {
			
				return false;
			}
		}
		return true;
	}
	

}
