//Write a program to find sum of all prime numbers in a given array.

import java.util.Scanner;

public class SumOfPrimes {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		if(num<=0)
		{
			
			System.out.println("Enter a valid siz of array");
			
		}
		int[] arry = new int[num];
		System.out.println("Enter Elements into array");
		for(int i=0;i<num;i++)
		{
			
			arry[i] = sc.nextInt();
			
		}
		
		int result = primesum(arry);
		System.out.println("Sum of enterd numbers are " + result);
		
	}
	public static boolean primecheck(int n)
	{
		if(n<=1)
		{
			return false;
		}
		for(int i=2;i<n;i++)
		{
			if(n%i==0)
			{
				return false;
			}
		
		}
		return true;
		
	}
	public static int primesum(int[] arr)
	{
		
		int sum = 0;
		for(int s : arr)
		{
		if(primecheck(s))
		{
			sum=sum+s;
		}
		}
		return sum;
		
	}
}
