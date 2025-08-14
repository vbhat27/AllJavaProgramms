import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class ArrayDupes {

	public static void main(String[] args) {
		
		//Method 1:0(nxn) worst solution
		int[] nums = {1,2,1,3,3,34,5,6,7,9,9,9};
		ArrayList<Integer> newNums = new ArrayList<>();
		
		int count = 0;
		for(int i=0;i<nums.length;i++) {          //i = 1
			
			for(int j=i+1;j<nums.length;j++)      //j=1
			{
			
			if(nums[i]==nums[j]) {				//1==2?	==1
				
				count++;
				if(!newNums.contains(nums[i])) {
					
					System.out.println("Number of occurances of "+ newNums);
					newNums.add(nums[i]);
					
				}
				break;
			}
	
	}
			
		
	}
		
		//Method 2:  Using hashset:It stores Unique values
		
		String[] names = {"Java","C","Ruby","Java","C","Python"};
		Set<String> dupes = new HashSet<String>();
		
		for(String name : names) {
			
			//If the value is already present in the set then the condition will become false and it will print the dupe values
			if(dupes.add(name)==false) {
				
				System.out.println("Dupes in a array are : " + name);
				
			}
			
		}
		
		//Method 3:  Using hashMap:It stores Unique values
		
		
		
	}
	
	
	
	
	
}
