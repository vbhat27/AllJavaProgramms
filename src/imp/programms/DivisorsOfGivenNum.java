//Program To Print All The Divisors Of A Given Number
//Divisor of 4 is 1,2,4

package imp.programms;

import java.util.Scanner;

public class DivisorsOfGivenNum {

	static void divisors(int n) {

		int i = 0;

		// Starting the loop with 1 since numb cannot be divisible 0
		// Checking if the n should be greater and equal to square root of i
		for (i = 1; i * i <= n; i++) {

			// Check if the reminder of n is zero when divided by i if yes then print the
			// value
			if (n % i == 0) {

				System.out.println(i);

			}

		}
		// Using reverse for loop to display the second part of result in ascending
		// order
		for (; i >= 1; i--) {

			if (n % i == 0 && i != (n / i)) {
				System.out.println(n / i);

			}

		}

	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		

		int n = sc.nextInt();

		divisors(n);

	}

}
