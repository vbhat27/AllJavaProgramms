//Program to find the GDC(Greatest common divisor) and HCF(Highest common factor) between 2 numbers

package imp.programms;

import java.util.Scanner;

//Method 1: Using Brute Force algorithm
//Find the min of given 2 nums
//Iterate it from the last element
//Divide both nums with each element check if the both the nums reminder is 0
//Once GDC  is found break out of the loop

public class GDCandHCF {

	static void bruteForceWay(int a,int b) {
		
		int min = 0;
		
		if(a<min) {
			
			min = a;
		}
		else {
			
			min = b;
		}
		for(int i=min;i>=1;i--) {
			
			if(a%i==0 && b%i==0) {
				
				System.out.println(i);
				break;
			}
			
		}
		
	
	}
	
	//Method 2: Using Euclid of Alexanndria's algorithm
	//Formula is: find the greatest among 2 nums and substract the value with min num
	//Place the reminder in max position and again continue the process
	//Stop once both the values becomes zero
	
	static int euclidsWay(int a,int b) {
		
		while(a!=b) {
			
			if(a>b) {
				
				a=a-b;
			}
			else if(b>a){
				
				b=b-a;
				
			}
			
		}
		return a;
		
	}
	
	//Method 3:Gabriel Lame's method
	//Using this method we should divide the highest num by smallest num and reminder should be stored in highest num place
	//Continue this same until one of the num becomes zero
	//Number which is not zero will be our GDC
	
	static int gabrielLameWay(int a, int b) {
		
		while(a!=0 && b!=0) {
			
			if(a>b) {
				
				a=a%b;
			}
			else if(b>a) {
				
				b=b%a;
			}
		}
		if(a!=0) {
			
			return a;
		}
		else {
			return b;
		}
		
	}
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter a = ");
		int a  = scan.nextInt();
		
		System.out.println("Enter b = ");
		int b  = scan.nextInt();
		
		//bruteForceWay( a, b);
		
		//System.out.println(euclidsWay(a,b));
		
		System.out.println(gabrielLameWay(a, b));
	}

}
