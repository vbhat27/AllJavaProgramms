//Java program to print the factorial of a given number
// Ex: Factorial of 3 is = 1*2*3
package imp.programms;

import java.util.Scanner;

public class FactorialOfNum {

	
	static int factCalc(int n) {
	
		int res = 1;
		for(int i=1;i<=n;i++) {
		
		res = res * i;
	
		}
		return res;
	}
	public static void main(String[] args) {
		
		System.out.println("Enter a numb");
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println(factCalc(n));

	}

}
