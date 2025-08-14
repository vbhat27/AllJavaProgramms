//How To Rotate An Array In Java K times

package arrays.programm;

public class RotateKTimes {
	
	//Algorithm: 
	//Create swap function with below steps:
	//Divide the array into 2 parts and swap the first part from start to 0 to k-1
	//Swap the next part from start as k to arr.length-1
	//Swap the entire array starting from 0 to arr.length-1
	
	//Create a function to rotate the array
	//If the array has to be rotated +ve number of times then k % arr.length 
	//Significance of using above step is after 5th time rotation array will start the same rotation
	//If the array has to be rotated -ve number of times then k + arr.length 

	static void swapping(int[] arr, int start, int end) {
		
		while(start<end) {
		
		int temp = arr[start];
		arr[start] = arr[end];
		arr[end] = temp;
		
		start++;
		end--;
		
		
		}
	}
	
	static void rotate(int[] arr,int k) {
		
		k = k % arr.length;
		
		if(k<0) {
			
			k = k + arr.length;
			
		}
		
		swapping(arr,0,k-1);
		swapping(arr,k,arr.length-1);
		swapping(arr,0,arr.length-1);
		
	}
	
	public static void main(String[] args) {
		
		int[] arr = {1,2,3,4,5};
		
		
		for(int i =0 ;i <arr.length;i++) {
			
			
			System.out.print(arr[i] + " ");
			
		}
		
		System.out.println();
		
		int k = 2;
		
		rotate(arr,k);
		
		for(int i =0 ;i <arr.length;i++) {
			
			
			System.out.print(arr[i] + " ");
			
		}

		
	}

}
