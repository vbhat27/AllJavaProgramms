//Java program to shift zeros to the right
package imp.programms;

import java.util.Arrays;
import java.util.Scanner;

public class ZeroShifting {

	
	static int[] shifting(int[] a) {
		
		int count =0;
		int[] storing = new int[a.length];
		
		if(a.length==1){
			return a;
		}
		
		for(int arr : a) {
			
			if(arr!=0) {
				
				storing[count] = arr;
				count++;
			}
			
		}
		return storing;
	}
	
	
	//Java program to shift the zeros to the left
	
	static int[] leftShifting(int[] a) {
		
		int newarr = a.length-1;                 //10-1=9
		
		for(int i = a.length-1;i>=0;i--) {			
			
			
			if(a[i]!=0) {
				
				a[newarr] = a[i];			//[1,2,3,4,5]
				newarr--;
				
			}
			
			
		}
		for(int i=0;i<=newarr;i++) {
			
			a[i] = 0;			//[0,0,0,0,0,0,1,2,3,4,5]
		}
			
		return a;
		
	}
	
	public static void main(String[] args) {
		
		System.out.println("Enter an array : ");
		
		int[] a = {1,0,2,0,0,3,4,0,5,0,0};
		
		//System.out.println(Arrays.toString(shifting(a)));
	
		System.out.println(Arrays.toString(leftShifting(a)));

	}

}
