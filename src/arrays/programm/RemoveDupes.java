//Java program to remove Duplicates From Sorted Array


package arrays.programm;

public class RemoveDupes {

	static int duplicates(int[] arr) {
		
		
		int rd = 0;
		
		for(int i = 0; i<arr.length ;i ++) {
			
			if(arr[rd] !=arr[i]) {
				
				rd++;
				arr[rd] = arr[i];
				
			}
			
		}
		
		return rd+1;
		
	}
	
	public static void main(String[] args) {
		
		int[] arr = {1,1,2,2,3,3,4,5,6,6};
		
		for(int i=0;i<arr.length;i++) {
			
			
			System.out.print(arr[i] + " ");
			
		}
		System.out.println();
		
		int rd = duplicates(arr);
		
		for(int i=0;i<rd;i++) {
			
			
			System.out.print(arr[i]  + " ");
			
		}
		
	}

}
