//Write a program to find second largest number in an integer array?

import java.util.Arrays;

public class SecondLargest {

	public static void main(String[] args){
		
		
		int[] arr = {3,6,1,9,3,10};
		int sizee = arr.length;
		Arrays.sort(arr);
		int res = arr[sizee-2];
		System.out.println(res);
		
		
		int temp;
		int size;
	    int array[] = {10, 20, 25, 63, 96, 57};
	    size = array.length;

	    for(int i = 0; i<size; i++ ){
	         for(int j = i+1; j<size; j++){

	            if(array[i]>array[j]){     
	               temp = array[i];
	               array[i] = array[j];
	               array[j] = temp;
	            }
	         }
	      }
	      System.out.println("Second second largest number is:: "+array[size-2]);
	   

}
}
