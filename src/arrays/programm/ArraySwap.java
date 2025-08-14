//Java program to Reverse An Array
package arrays.programm;

public class ArraySwap {
	
	//Algorithm:
	//take 3 integers i,j and temp
	//Initialize i=0 it will store first element of an array
	//Initialize j = arr.length-1 since it will store last element of the array
	//Initialize temp=0 so that it help in swapping
	//Take a while loop and check if the i is less than j element
	//Swalp the elements of temp,arr[i] and arr[j]
	//increment i and decrement j
	
	
	static void reverse(int[] arr)
	{
		int i = 0;
		int j = arr.length-1;
		int temp =0;
		
		while(i<j) {
			
			temp = arr[i];
			arr[i] =arr[j];
			arr[j] = temp;
			
			i++;
			j--;
			
			
		}
		
		
		
	}
	
	public static void main(String[] args) {
		
		int[] arr = {1,2,3,4,5};
		
		
		for(int i=0;i<arr.length;i++) {
			
			System.out.print(arr[i]);
		}
		
		System.out.println();
		System.out.println("==============================");
		
		reverse(arr);
		
		for(int i=0;i<arr.length;i++) {
			
			System.out.print(arr[i]);
		}
		

	}

}
