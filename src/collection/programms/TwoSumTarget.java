package collection.programms;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSumTarget {

	
	static int[] findTwoSum(int num[],int target) {
		
		HashMap<Integer,Integer> map  = new HashMap<>();
		
		for(int i=0;i<num.length;i++) {
		
			int extra = target-num[i];
			
			if(map.containsKey(extra)) {
				
				return new int[] {map.get(extra),i};
				
			}
			
			map.put(num[i], i);
			
		}
		return null;
	}
	
	public static void main(String[] args) {
		
		int num[] = {1,3,4,9,5};
		int target = 9;
		int result[] = findTwoSum(num,target);
		System.out.println(Arrays.toString(result));
		
		
	}

}
