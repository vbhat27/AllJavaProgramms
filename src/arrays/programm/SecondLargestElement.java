 package arrays.programm;

public class SecondLargestElement {
	
//Algorithm:
//Select an array of integers
//Take 2 integers max1 and max2
//Check in if condition if the max1 is greater than max2.Then store max2 value into max1.Else store the value of max1 into max2
//Start the for loop from 2nd index and Check if the value is less than 2nd index then store the value in max2
//Check if index of 2 is greater than max1. If yes then store the value in max1 in max2 first and then store the value of second index in max1
	//Return max2 value

	
	static int findSecondLarge(int[] arr) {
		
		int max1 = arr[0];
		int max2 = arr[1];
		
		if(max1>max2) {
			
			max2 =max1;
			max1 = max2;
			
		}
		else {
			
			max1 = max2;
			max2 = max1;	
			
		}
		for(int i = 2;i<arr.length;i++) {
			
			if(arr[i]<max2) {
				
				arr[i] = max2;
				
			}
			else if(arr[i]>max1) {
				
				max1 = max2;
				arr[i] = max1;
				
			}
			
		}
		
		return max2;
		
	}
	
	

	public static void main(String[] args) {
		
		int[] arr = {2,67,34,25,90};
		
		
		System.out.println(findSecondLarge(arr));
		

	}

}
