//Java program to find the position of the given number in an array using linear search

package arrays.programm;

public class LinearSearch {
	
	//Algorithm:
	//Take an array arr with some elements
	//Take a for loop and iterate through out the array till it reached the length of n array
	//In a if condition check if the array is present in the i'th position
	//Return i if true 
	//Return -1 if false
			
	
	static int findingElement(int[] arr,int key)
	{
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i] == key) {
				
				return i;
				
			}
			
		}
		return -1;
		
		
	}
	public static void main(String[] args) {
		
		
		int[] arr = {10,155,99,78,36,1};
		int key = 2;

//		Scanner scan = new Scanner();
//		scan.nex
		
		System.out.println("Position of the key is in " + findingElement(arr,key) + "th  position");
		
	}

}
