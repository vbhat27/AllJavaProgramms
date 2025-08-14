
public class SumOf2Arrays {

	public static void main(String[] args) {

		int[] arr = {5, 6, 7, 8, 9};
	       int[] arr1 = {9, 10, 6, 7, 8}; 
	       
	       int sum = 0;
	       int sum2 = 0;
	       
	       for(int i=0;i<arr.length;i++){
	           
	           if(arr[i]==6||arr[i]==7||arr[i]==8){
	               
	               sum=sum+arr[i];

	           }
	           
	       }
	    System.out.println("Sum = " + sum);
	    
	       for(int j=0;j<arr1.length;j++){
	           
	           if(arr1[j]==6||arr1[j]==7||arr1[j]==8){
	               
	               sum2=sum2+arr1[j];

	           }
	   
	    }
	    System.out.println("Sum = " + sum2);
	    int total = sum+sum2;
	    System.out.println("Sum of both the arrays = " + total );

	}

}
