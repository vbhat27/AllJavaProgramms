package imp.programms;

import java.util.Scanner;

public class TrailingZeros {
	
	static int zeroTrails(int n) {
		
		int result = 0 ;
		int powOf5 = 5;
		
		//Loop will exit with the n value becomes smaller than powerof5
		while(n>=powOf5) {
			
			//This step will divide the given number by 5
			//If n = 10, 0 + 10/5 = 2
			result = result + (n/powOf5);
			
			//Multiplying the powOf5 by 5
			powOf5 = powOf5 *5;
			
		}
		
		return result;
	}

	public static void main(String[] args) {
		
		
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		
		System.out.println("Number of Trailing zeros are = " + zeroTrails(n));

	}

}
