import java.util.ArrayList;
import java.util.Arrays;

public class ArrayEvenOdd {

	public static void main(String[] args) {
		      
		      int[] arrays = {1,6,2,3,8,9};
		      Arrays.sort(arrays);
		      ArrayList<Integer> even = new ArrayList<>();
		      
		      ArrayList<Integer> odd = new ArrayList<>();
		      
		     //System.out.println(Arrays.toString(arrays));
		      
		      for(int i=0;i<arrays.length;i++){
		          
		          if(arrays[i]%2==0){
		              
		              
		              even.add(arrays[i]);
		              
		          }
		          else{
		             odd.add(arrays[i]);
		              
		          }
		              
		          
		      }
		    System.out.println("Given array is even " + even);
		    System.out.println("Given array is even " + odd);
		         
     
		    }
		}
	
