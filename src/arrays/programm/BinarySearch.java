//Java program to find the position of the given number in an array using Binary Search

package arrays.programm;

import java.util.Arrays;

public class BinarySearch {

	
//Algorithm:
//Take an array and sort it.
//Take a key for which the position should be found
//Take 3 integers low,mid and high
//Using while loop check the condition if the low value is smaller or equal to high value
//Get the mid value by formula mid = (low+high)/2
//Check if the given value is equal to mid then return i'th position
//Check if the given value is higher than mid value then low = mid-1 and  high should not be changed
//Check if the given value is lower than mid value then high = mid+1 and low should not be changed
//None of the condition satisfies then return -1
	
	
	static int findingPosition(int[] arr,int key) {
		
		int low = 0;
		int high = arr.length-1;
		int mid =0;
		
		
		while(low <= high) {
			
			mid = (low+high)/2;
			
			if(key == arr[mid]) {
				
				return mid;
				
			}
			else if(key < arr[mid]) {
				
				high = mid-1;
				
				
				//Commenting the below line since anyway high value wont change
				//high = high;
				
			}
			else {
				
				low = mid+1;
				
				//Commenting the below line since anyway high value wont change
				//low = low;
				
			}
			
		}
		
		return -1;
		
	}
	
	
	public static void main(String[] args) {
		
		int[] arr = {1,2,3,4,5,6};
		
		Arrays.sort(arr);
		int key = 3;

		System.out.println("Position of the key is in " + findingPosition(arr,key) + "th  position");

	}

}
