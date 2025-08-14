//Program to Find Ceil & Floor Of An Number In A Sorted Array
//What is ceil: Ceil is nothing but if the number is present in an array then in a ceil or else the next highest value is ceil
//What is floor: Floor is nothing but the number is present in an array then in a floor or else the next highest lowest is floor.

package arrays.programm;

public class CeilAndFloor {
	
//Algorithm:
//To find the ceil and floor we can use binary search.
//If the mid value is given number then thats ceil/floor.
//For ceil If the the given number do not exists then the low value will be ceil.
//For floor If the the given number do not exists then the high value will be floor.	

	static int findingCeil(int[] arr,int key) {
		
		
		int low = 0;
		int high = arr.length-1;
		int mid = 0;
		
		while(low <= high) {
			
			
			mid = (low+high)/2;
			
			if(key == mid) {
				
				return arr[mid];	
				
			}
			else if(key < arr[mid]){            
				
				
				high = mid-1;
				
			}
			else{
				
				low = mid+1;
		
			}
			
			
		}
		if(key<arr.length) {
			
			return arr[low];
		}
		
		return -1;

	}
	
static int findingFloor(int[] arr,int key) {
		
		
		int low = 0;
		int high = arr.length-1;
		int mid = 0;
		
		while(low <= high) {
			
			
			mid = (low+high)/2;
			
			if(key == mid) {
				
				return arr[mid];	
				
			}
			else if(key < arr[mid]){            
				
				
				high = mid-1;
				
			}
			else{
				
				low = mid+1;
		
			}
			
			
		}
		
		//This line is to check if the provided key inside the positive number of indexs 
		if(key >= 0 ) {
		 
			return arr[high];
		}
		
		return -1;
	}
	
	
	public static void main(String[] args) {
		
		int[] arr = {1,25,30,63,69};
		
		int key = 62;
		
		
		System.out.println(findingCeil(arr,key));
		
		System.out.println(findingFloor(arr,key));
		
	}
		

}
