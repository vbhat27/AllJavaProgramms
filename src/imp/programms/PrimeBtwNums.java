
//Java program to print the prime number between given number
package imp.programms;

import java.util.Scanner;

public class PrimeBtwNums {

	static void sievePrintPrimes(int n) {
		
		//Storing the n+1 value in an boolen array
		boolean[] prime  = new boolean[n+1];
		
		
		//Starting the loop from 2
		//Checking if i is less then square root of n because the numbers which are prime are square roots of its divisible ex:4,9,25 for these divisible are 2,3,5.. which are primes
		//Incrementing i
		for(int i=2;i*i<=n;i++) {
			
			//Checking if the i value is false
			if(prime[i]==false) {
				
				//Starting the looping from i+2 so that its NOT a prime and we should mark it as true
				//We should consider only false values
				for(int j=i+i;j<=n;j=j+i) {
					
					//Stories the non prime values as true in prime[j] array
					prime[j] = true;
					
				}
				
			}
			
			
		}
		System.out.println("Prime numbers between given number is = ");
		for(int i=2;i<=n;i++) {
			
			if(prime[i]==false) {
				
				System.out.println(i);
			}
		}
		
	}
	
	
	public static void main(String[] args) {
		
		
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		sievePrintPrimes(n);
		

	}

}
