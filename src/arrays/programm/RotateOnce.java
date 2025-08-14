//Java program to rotate array by once

package arrays.programm;

public class RotateOnce {

	
	
	//Algorithm:
	//Take an array arr
	//Store the first element of the array in temp ie temp = arr[0]
	//Using for loop go from 1 to till arr(length)
	//assign arr[i] to arr[length-1] so that the position will be shifted before one
	//Swap temp variable with last number ie arr.length-1
	
	
	
	static void rotate(int[] arr) {
		
		int temp = arr[0];
		
		for(int i =1; i <arr.length;i++) {
			
			
			arr[i-1] = arr[i];
			
			
		}
		arr[arr.length-1] = temp;
		
	}
	public static void main(String[] args) {
		
		
		int[] arr = {1,2,3,4,5};
		
		for(int i = 0; i<arr.length ; i++) {
			
			System.out.print(arr[i] + " ");
			
		}
		System.out.println();
		System.out.println("----------");
		
		rotate(arr);
		
		for(int i = 0; i<arr.length ; i++) {
			
			System.out.print(arr[i] + " ");
			
		}
		
	}

}
